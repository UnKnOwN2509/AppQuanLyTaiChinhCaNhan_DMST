package com.dmst.luongngay

import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.domain.NotificationParser
import com.dmst.luongngay.domain.ParseResult
import com.dmst.luongngay.model.BatteryLevel
import com.dmst.luongngay.model.MonthBudgetState
import com.dmst.luongngay.model.MvpValidationMetrics
import com.dmst.luongngay.model.TransactionRecord
import com.dmst.luongngay.model.TransactionStatus
import com.dmst.luongngay.model.TransactionType
import com.dmst.luongngay.model.UatFeedbackEntry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BudgetAndParserTest {

    @Test
    fun testTwentyNotificationSamples_100PercentAccuracy() {
        val samples = NotificationParser.buildTwentyTestNotifications()
        assertEquals(20, samples.size)

        var validCount = 0
        var noiseBlockedCount = 0

        for (sample in samples) {
            val result = NotificationParser.parse(sample.packageName, sample.title, sample.text)
            if (sample.expectedValid) {
                assertTrue("Expected valid for: ${sample.text}", result is ParseResult.ValidTransaction)
                validCount++
            } else {
                assertTrue("Expected blocked noise for: ${sample.text}", result is ParseResult.FilteredNoise)
                noiseBlockedCount++
            }
        }

        assertEquals(10, validCount)
        assertEquals(10, noiseBlockedCount)
    }

    @Test
    fun testFinancialBatteryThresholds_SafeCautionOverLimit() {
        val base = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedRentVnd = 1_500_000L,
            fixedUtilitiesVnd = 300_000L,
            fixedOtherVnd = 0L,
            priorDaysPersonalSpentVnd = 0L,
            todayPersonalSpentVnd = 0L,
            currentDayOfMonth = 1,
            totalDaysInMonth = 30
        )
        // Pool = 2.700.000 -> daily = 90.000
        val safeSnap = BudgetCalculator.computeSnapshot(base)
        assertEquals(90_000L, safeSnap.todayDailyAllowanceVnd)
        assertEquals(BatteryLevel.SAFE, safeSnap.batteryLevel)

        // Spend 55k -> remaining 35k (39% -> CAUTION)
        val cautionSnap = BudgetCalculator.computeSnapshot(base.copy(todayPersonalSpentVnd = 55_000L))
        assertEquals(BatteryLevel.CAUTION, cautionSnap.batteryLevel)

        // Spend 80k -> remaining 10k (11% -> OVER_LIMIT)
        val overSnap = BudgetCalculator.computeSnapshot(base.copy(todayPersonalSpentVnd = 80_000L))
        assertEquals(BatteryLevel.OVER_LIMIT, overSnap.batteryLevel)
    }

    @Test
    fun testOverspend150Percent_RolloverKeepsNextDayPositive() {
        val state = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedRentVnd = 1_500_000L,
            fixedUtilitiesVnd = 300_000L,
            fixedOtherVnd = 0L,
            priorDaysPersonalSpentVnd = 0L,
            todayPersonalSpentVnd = 135_000L, // 150% cua 90k
            currentDayOfMonth = 1,
            totalDaysInMonth = 30
        )

        val rolled = BudgetCalculator.rolloverToNewDay(state, newDayOfMonth = 2)
        val nextSnap = BudgetCalculator.computeSnapshot(rolled)

        assertEquals(45_000L, rolled.lastRecalibrationDeltaVnd)
        assertTrue(rolled.lastRecalibrationPerDayVnd > 0L)
        assertTrue(nextSnap.todayDailyAllowanceVnd >= 10_000L)
    }

    @Test
    fun testLargeAllowanceIncome_TriggersFixedCostPrompt() {
        val initial = MonthBudgetState(monthlyAllowanceVnd = 0L, needsAllowanceSetupPrompt = false)
        val income = TransactionRecord(
            id = "inc-1",
            bankName = "MB Bank",
            packageName = "com.mbmobile",
            type = TransactionType.INCOME,
            amountVnd = 4_500_000L,
            note = "Tro cap dau thang"
        )
        val (updated, _) = BudgetCalculator.applyTransaction(initial, income)
        assertEquals(4_500_000L, updated.monthlyAllowanceVnd)
        assertTrue(updated.needsAllowanceSetupPrompt)
    }

    @Test
    fun testSplitBill_DoesNotReduceTodayPersonalAllowance() {
        val state = MonthBudgetState(nextExpenseIsSplitBill = true)
        val expense = TransactionRecord(
            id = "tx-1",
            bankName = "MoMo",
            packageName = "com.mservice.momotransfer",
            type = TransactionType.EXPENSE,
            amountVnd = 180_000L,
            note = "Thanh toan lau nhom"
        )
        val (nextState, finalTx) = BudgetCalculator.applyTransaction(state, expense)
        assertEquals(TransactionStatus.PENDING_SPLIT, finalTx.status)
        assertEquals(0L, nextState.todayPersonalSpentVnd)
    }

    @Test
    fun testCognitivePauseMessage_GuiltFreeWhenOverspent() {
        val overspentState = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedRentVnd = 1_500_000L,
            fixedUtilitiesVnd = 300_000L,
            fixedOtherVnd = 0L,
            priorDaysPersonalSpentVnd = 0L,
            todayPersonalSpentVnd = 120_000L,
            currentDayOfMonth = 1,
            totalDaysInMonth = 30
        )
        val snap = BudgetCalculator.computeSnapshot(overspentState)
        val msg = BudgetCalculator.buildCognitivePauseMessage(snap)
        assertTrue(msg.contains("đã vượt"))
        assertTrue(msg.contains("san đều nhẹ"))

        val safeSnap = BudgetCalculator.computeSnapshot(overspentState.copy(todayPersonalSpentVnd = 20_000L))
        val safeMsg = BudgetCalculator.buildCognitivePauseMessage(safeSnap)
        assertTrue(safeMsg.contains("suất cơm cuối tháng"))
    }

    @Test
    fun testSafeStreak_IncrementsOnSafeDayAndResetsOnOverspend() {
        val base = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedRentVnd = 1_500_000L,
            fixedUtilitiesVnd = 300_000L,
            fixedOtherVnd = 0L,
            safeStreakDays = 3,
            todayPersonalSpentVnd = 40_000L,
            currentDayOfMonth = 1,
            totalDaysInMonth = 30
        )
        val afterSafeDay = BudgetCalculator.rolloverToNewDay(base, newDayOfMonth = 2)
        assertEquals(4, afterSafeDay.safeStreakDays)

        val afterOverspendDay = BudgetCalculator.rolloverToNewDay(
            afterSafeDay.copy(todayPersonalSpentVnd = 200_000L),
            newDayOfMonth = 3
        )
        assertEquals(0, afterOverspendDay.safeStreakDays)
    }

    @Test
    fun testLearningDecision_PersevereIteratePivotAndInsufficientData() {
        val metrics = MvpValidationMetrics(pauseTriggeredCount = 5, impulseAvoidedCount = 2)

        val (insufficientTitle, _) = BudgetCalculator.computeLearningDecision(
            metrics,
            listOf(UatFeedbackEntry("1", "An", 5, 5, 5, "Tốt"))
        )
        assertTrue(insufficientTitle.contains("Đang thu thập"))

        val highFeedbacks = listOf(
            UatFeedbackEntry("1", "An", 5, 5, 4, "Hay", wouldRecommend = true),
            UatFeedbackEntry("2", "Bình", 4, 5, 5, "Dễ dùng", wouldRecommend = true),
            UatFeedbackEntry("3", "Chi", 5, 4, 4, "Ổn", wouldRecommend = true)
        )
        val (persevereTitle, _) = BudgetCalculator.computeLearningDecision(metrics, highFeedbacks)
        assertTrue(persevereTitle.contains("Persevere"))

        val midFeedbacks = listOf(
            UatFeedbackEntry("1", "An", 3, 4, 3, "Tạm", wouldRecommend = true),
            UatFeedbackEntry("2", "Bình", 3, 3, 4, "Cần gọn hơn", wouldRecommend = false),
            UatFeedbackEntry("3", "Chi", 4, 3, 3, "Hơi dài", wouldRecommend = true)
        )
        val (iterateTitle, _) = BudgetCalculator.computeLearningDecision(metrics, midFeedbacks)
        assertTrue(iterateTitle.contains("Iterate"))

        val lowFeedbacks = listOf(
            UatFeedbackEntry("1", "An", 2, 2, 2, "Khó dùng", wouldRecommend = false),
            UatFeedbackEntry("2", "Bình", 2, 3, 2, "Chưa phù hợp", wouldRecommend = false),
            UatFeedbackEntry("3", "Chi", 1, 2, 2, "Không cần", wouldRecommend = false)
        )
        val (pivotTitle, _) = BudgetCalculator.computeLearningDecision(metrics, lowFeedbacks)
        assertTrue(pivotTitle.contains("Pivot"))
    }
}
