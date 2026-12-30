package com.dmst.luongngay

import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.domain.NotificationParser
import com.dmst.luongngay.domain.ParseResult
import com.dmst.luongngay.model.BatteryLevel
import com.dmst.luongngay.model.MonthBudgetState
import com.dmst.luongngay.model.SavingsGoal
import com.dmst.luongngay.model.SubscriptionTier
import com.dmst.luongngay.model.TransactionRecord
import com.dmst.luongngay.model.TransactionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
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
    fun testVietnameseBankFormats_UppercaseVndAndFillerWordsAndTrailingPromo() {
        val uppercaseRes = NotificationParser.parse(
            "com.mservice.momotransfer",
            "MoMo",
            "Thanh toán thành công 45.000Đ tại Căng tin Bách Khoa."
        )
        assertTrue(uppercaseRes is ParseResult.ValidTransaction)
        assertEquals(45_000L, (uppercaseRes as ParseResult.ValidTransaction).record.amountVnd)
        assertEquals(TransactionType.EXPENSE, uppercaseRes.record.type)

        val fillerRes = NotificationParser.parse(
            "com.VCB",
            "Vietcombank",
            "Số tiền giao dịch: -35.000 VNĐ lúc 12:00. Ưu đãi hoàn tiền khi mở thẻ mới."
        )
        assertTrue(fillerRes is ParseResult.ValidTransaction)
        assertEquals(35_000L, (fillerRes as ParseResult.ValidTransaction).record.amountVnd)
        assertEquals(TransactionType.EXPENSE, fillerRes.record.type)

        val transferInRes = NotificationParser.parse(
            "com.mbmobile",
            "MB Bank",
            "Nhận được 120.000 VNĐ từ Nguyen Van A."
        )
        assertTrue(transferInRes is ParseResult.ValidTransaction)
        assertEquals(120_000L, (transferInRes as ParseResult.ValidTransaction).record.amountVnd)
        assertEquals(TransactionType.INCOME, transferInRes.record.type)

        // MoMo OTT formats (both expense & income, including cross-bank text)
        val momoCases = listOf(
            Triple("Chuyển tiền thành công", "Bạn đã chuyển thành công 50.000đ đến Vietcombank NGUYEN VAN A.", Pair(TransactionType.EXPENSE, 50_000L)),
            Triple("Chuyển tiền đến ngân hàng", "Bạn vừa chuyển tiền đến Vietcombank 120.000đ.", Pair(TransactionType.EXPENSE, 120_000L)),
            Triple("Rút tiền thành công", "Rút tiền thành công 100.000đ về tài khoản Vietcombank.", Pair(TransactionType.EXPENSE, 100_000L)),
            Triple("Nhận tiền", "NGUYEN VAN B vừa chuyển cho bạn 100.000đ.", Pair(TransactionType.INCOME, 100_000L)),
            Triple("Nạp tiền thành công", "Bạn đã nạp thành công 200.000đ vào ví MoMo từ Vietcombank.", Pair(TransactionType.INCOME, 200_000L)),
            Triple("Nạp tiền điện thoại", "Nạp tiền điện thoại thành công 50.000đ cho số 0912345678.", Pair(TransactionType.EXPENSE, 50_000L)),
            Triple("Thanh toán thành công", "Thanh toán thành công 45.000đ tại Căng tin. Tặng bạn ưu đãi hoàn xu!", Pair(TransactionType.EXPENSE, 45_000L))
        )
        for ((title, body, expected) in momoCases) {
            val res = NotificationParser.parse("com.mservice.momotransfer", title, body)
            assertTrue("Expected valid MoMo OTT for: $title | $body", res is ParseResult.ValidTransaction)
            val rec = (res as ParseResult.ValidTransaction).record
            assertEquals("MoMo", rec.bankName)
            assertEquals("Wrong type for: $body", expected.first, rec.type)
            assertEquals("Wrong amount for: $body", expected.second, rec.amountVnd)
        }

        // SMS OTT across all 6 supported banks/wallets & SMS noise filtering
        data class SmsCase(
            val pkg: String,
            val title: String,
            val body: String,
            val expectedValid: Boolean,
            val expectedBank: String = "",
            val expectedType: TransactionType? = null,
            val expectedAmount: Long = 0L
        )
        val smsCases = listOf(
            SmsCase("com.google.android.apps.messaging", "Vietcombank", "SD TK 1029****88 -50,000 VND luc 12:15. So du: 1,800,000 VND", true, "Vietcombank", TransactionType.EXPENSE, 50_000L),
            SmsCase("com.vivo.message", "VCB", "So du TK 1029****88 giam 75,000 VND luc 18:00. So du hien tai 1,725,000 VND", true, "Vietcombank", TransactionType.EXPENSE, 75_000L),
            SmsCase("com.google.android.apps.messaging", "Vietcombank", "So du TK 1029****88 tang 150,000 VND tu MOMO. SD: 1,875,000 VND", true, "Vietcombank", TransactionType.INCOME, 150_000L),
            SmsCase("com.samsung.android.messaging", "MBBANK", "TK 0987****12|GD: -35,000VND|09/01/26 12:30|SD: 1,200,000VND|ND: Coffee", true, "MB Bank", TransactionType.EXPENSE, 35_000L),
            SmsCase("com.android.mms", "MB", "TK 0987****12|GD: +200,000VND|09/01/26 13:00|SD: 1,400,000VND|ND: Tro cap", true, "MB Bank", TransactionType.INCOME, 200_000L),
            SmsCase("com.android.mms", "VietinBank", "TK 1088****22|GD: -22,000VND|SD: 900,000VND|ND: Banh mi", true, "VietinBank iPay", TransactionType.EXPENSE, 22_000L),
            SmsCase("com.google.android.apps.messaging", "CTG", "TK 1088****22 +500,000 VND Nhan tien chuyen khoan. SD: 1,400,000 VND", true, "VietinBank iPay", TransactionType.INCOME, 500_000L),
            SmsCase("com.google.android.apps.messaging", "BIDV", "TK 2151****09 GD: -40,000 VND luc 08:20. SD: 800,000 VND", true, "BIDV SmartBanking", TransactionType.EXPENSE, 40_000L),
            SmsCase("com.vivo.message", "BIDV", "TK 2151****09 GD: +300,000 VND luc 19:10. SD: 1,100,000 VND", true, "BIDV SmartBanking", TransactionType.INCOME, 300_000L),
            SmsCase("com.samsung.android.messaging", "Techcombank", "Bien dong so du: -60,000 VND tai Circle K. So du: 2,000,000 VND", true, "Techcombank", TransactionType.EXPENSE, 60_000L),
            SmsCase("com.google.android.apps.messaging", "TCB", "Bien dong so du: +400,000 VND Nhan tien luong part-time.", true, "Techcombank", TransactionType.INCOME, 400_000L),
            SmsCase("com.vivo.message", "Tin nhắn", "MoMo: Bạn đã chuyển thành công 50.000đ đến Vietcombank.", true, "MoMo", TransactionType.EXPENSE, 50_000L),
            SmsCase("com.google.android.apps.messaging", "MoMo", "Bạn vừa nhận được +90.000đ từ TRAN THI B.", true, "MoMo", TransactionType.INCOME, 90_000L),
            SmsCase("com.google.android.apps.messaging", "Vietcombank", "Ma OTP xac thuc giao dich la 123456. Khong chia se cho bat ky ai.", false),
            SmsCase("com.vivo.message", "MBBANK", "Uu dai HOT: Nhan voucher giam gia 100.000d khi thanh toan QR!", false),
            SmsCase("com.google.android.apps.messaging", "Mẹ", "Con nhận được 2.000.000đ mẹ gửi chưa?", false),
            SmsCase("com.android.mms", "0981234567", "Toi nay an lau 150.000d nhe, chuyen khoan sau cung duoc.", false)
        )
        for (c in smsCases) {
            val res = NotificationParser.parse(c.pkg, c.title, c.body)
            if (c.expectedValid) {
                assertTrue("Expected valid SMS for: ${c.title} | ${c.body}", res is ParseResult.ValidTransaction)
                val rec = (res as ParseResult.ValidTransaction).record
                assertEquals(c.expectedBank, rec.bankName)
                assertEquals(c.expectedType, rec.type)
                assertEquals(c.expectedAmount, rec.amountVnd)
            } else {
                assertTrue("Expected blocked SMS noise for: ${c.title} | ${c.body}", res is ParseResult.FilteredNoise)
            }
        }

        // OTT/SMS 60s deduplication (same-bank blocked within 60s, cross-bank & >60s allowed)
        val baseTime = 1_700_000_000_000L
        val momoExpense = TransactionRecord(
            id = "tx-momo-1",
            bankName = "MoMo",
            packageName = "com.mservice.momotransfer",
            type = TransactionType.EXPENSE,
            amountVnd = 50_000L,
            note = "Chuyen tien den VCB",
            timestampMillis = baseTime
        )
        val momoSmsDuplicate = momoExpense.copy(
            id = "tx-momo-sms",
            packageName = "com.vivo.message",
            timestampMillis = baseTime + 15_000L
        )
        val vcbIncomeSameAmount = TransactionRecord(
            id = "tx-vcb-1",
            bankName = "Vietcombank",
            packageName = "com.VCB",
            type = TransactionType.INCOME,
            amountVnd = 50_000L,
            note = "Nhan tu MoMo",
            timestampMillis = baseTime + 2_000L
        )
        val momoLaterTx = momoExpense.copy(
            id = "tx-momo-later",
            timestampMillis = baseTime + 61_000L
        )
        val recent = listOf(momoExpense)
        assertTrue(NotificationParser.isDuplicateTransaction(momoSmsDuplicate, recent))
        assertFalse(NotificationParser.isDuplicateTransaction(vcbIncomeSameAmount, recent))
        assertFalse(NotificationParser.isDuplicateTransaction(momoLaterTx, recent))
    }

    @Test
    fun testFinancialBatteryThresholds_SafeCautionOverLimit() {
        val base = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedCostsVnd = 1_800_000L,
            priorDaysPersonalSpentVnd = 0L,
            todayPersonalSpentVnd = 0L,
            budgetRefillDay = 1,
            currentDayOfMonth = 1,
            cycleLengthDays = 30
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
            fixedCostsVnd = 1_800_000L,
            priorDaysPersonalSpentVnd = 0L,
            todayPersonalSpentVnd = 135_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 1,
            cycleLengthDays = 30
        )

        val rolled = BudgetCalculator.rolloverToNewDay(state, newDayOfMonth = 2)
        val nextSnap = BudgetCalculator.computeSnapshot(rolled)

        assertEquals(45_000L, rolled.lastRecalibrationDeltaVnd)
        assertTrue(rolled.lastRecalibrationPerDayVnd > 0L)
        assertTrue(nextSnap.todayDailyAllowanceVnd >= 10_000L)
    }

    @Test
    fun testIncome_AutoAddsToCurrentCycleBudgetAndSavings() {
        val initial = MonthBudgetState(
            monthlyAllowanceVnd = 4_000_000L,
            fixedCostsVnd = 1_500_000L,
            needsAllowanceSetupPrompt = false
        )
        val income = TransactionRecord(
            id = "inc-1",
            bankName = "MB Bank",
            packageName = "com.mbmobile",
            type = TransactionType.INCOME,
            amountVnd = 1_000_000L,
            note = "Thu nhap them trong thang"
        )
        val (updated, _) = BudgetCalculator.applyTransaction(initial, income)
        assertEquals(1_000_000L, updated.cycleExtraIncomeVnd)
        assertEquals(4_000_000L, updated.monthlyAllowanceVnd)
        assertFalse(updated.needsAllowanceSetupPrompt)

        val snap = BudgetCalculator.computeSnapshot(updated)
        assertEquals(5_000_000L, snap.cycleBudgetVnd)
        assertEquals(500_000L, snap.suggestedTenPercentVnd)
    }

    @Test
    fun testSafeStreak_IncrementsOnSafeDayAndResetsOnOverspend() {
        val base = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedCostsVnd = 1_800_000L,
            safeStreakDays = 3,
            todayPersonalSpentVnd = 40_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 1,
            cycleLengthDays = 30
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
    fun testSubscriptionTierPermissions_FreePlusPro() {
        assertFalse(SubscriptionTier.FREE.hasPlusFeatures)
        assertFalse(SubscriptionTier.FREE.hasProFeatures)

        assertTrue(SubscriptionTier.PLUS.hasPlusFeatures)
        assertFalse(SubscriptionTier.PLUS.hasProFeatures)

        assertTrue(SubscriptionTier.PRO.hasPlusFeatures)
        assertTrue(SubscriptionTier.PRO.hasProFeatures)
    }

    @Test
    fun testRefillDayCycle31Days_ElapsedRemainingAndRefillReset() {
        val midSameMonth = MonthBudgetState(
            budgetRefillDay = 5,
            currentDayOfMonth = 17,
            cycleLengthDays = 31
        )
        val snap1 = BudgetCalculator.computeSnapshot(midSameMonth)
        assertEquals(13, snap1.cycleDayElapsed)
        assertEquals(19, snap1.remainingDaysInMonth)

        val wrapMonth = MonthBudgetState(
            budgetRefillDay = 25,
            currentDayOfMonth = 5,
            cycleLengthDays = 31
        )
        val snap2 = BudgetCalculator.computeSnapshot(wrapMonth)
        assertEquals(12, snap2.cycleDayElapsed)
        assertEquals(20, snap2.remainingDaysInMonth)

        val beforeRefill = MonthBudgetState(
            budgetRefillDay = 5,
            currentDayOfMonth = 4,
            cycleLengthDays = 31,
            priorDaysPersonalSpentVnd = 1_200_000L,
            todayPersonalSpentVnd = 80_000L
        )
        val refilled = BudgetCalculator.rolloverToNewDay(beforeRefill, newDayOfMonth = 5)
        assertEquals(0L, refilled.priorDaysPersonalSpentVnd)
        assertEquals(0L, refilled.todayPersonalSpentVnd)
        assertEquals(5, refilled.currentDayOfMonth)
    }

    @Test
    fun testTenPercentSavingsAndGoals_DeductedFromPoolAndBurnRate() {
        val goals = listOf(SavingsGoal(id = "g1", name = "Ve xe ve que", targetVnd = 400_000L))
        val freeState = MonthBudgetState(
            monthlyAllowanceVnd = 5_000_000L,
            fixedCostsVnd = 1_500_000L,
            enableTenPercentSavings = true,
            subscriptionTier = SubscriptionTier.FREE
        )
        val freeSnap = BudgetCalculator.computeSnapshot(freeState, goals)
        assertEquals(500_000L, freeSnap.suggestedTenPercentVnd)
        assertEquals(0L, freeSnap.appliedTenPercentSavingsVnd)
        assertEquals(0L, freeSnap.savingsGoalsTotalVnd)
        assertEquals(3_500_000L, freeSnap.disposableMonthPoolVnd)

        val plusSnap = BudgetCalculator.computeSnapshot(
            freeState.copy(subscriptionTier = SubscriptionTier.PLUS),
            goals
        )
        assertEquals(500_000L, plusSnap.appliedTenPercentSavingsVnd)
        assertEquals(0L, plusSnap.savingsGoalsTotalVnd)
        assertEquals(3_000_000L, plusSnap.disposableMonthPoolVnd)

        val proSnap = BudgetCalculator.computeSnapshot(
            freeState.copy(subscriptionTier = SubscriptionTier.PRO),
            goals
        )
        assertEquals(500_000L, proSnap.appliedTenPercentSavingsVnd)
        assertEquals(400_000L, proSnap.savingsGoalsTotalVnd)
        assertEquals(900_000L, proSnap.totalSavingsReservedVnd)
        assertEquals(2_600_000L, proSnap.disposableMonthPoolVnd)

        // Spend 2.800.000 -> leaves 700.000 after fixed, short of 900.000 reserved by 200.000
        val overspentProSnap = BudgetCalculator.computeSnapshot(
            freeState.copy(
                subscriptionTier = SubscriptionTier.PRO,
                priorDaysPersonalSpentVnd = 2_800_000L
            ),
            goals
        )
        assertEquals(200_000L, overspentProSnap.savingsShortfallVnd)
        assertTrue(overspentProSnap.savingsAtRisk)
    }

    @Test
    fun testMidMonthPriorSpent_DeductedForBurnRateAndDailyAllowance() {
        val state = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedCostsVnd = 1_400_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 16,
            cycleLengthDays = 31,
            priorDaysPersonalSpentVnd = 1_500_000L
        )
        val snap = BudgetCalculator.computeSnapshot(state)
        assertEquals(3_100_000L, snap.disposableMonthPoolVnd)
        assertEquals(1_600_000L, snap.remainingMonthPoolVnd)
        assertEquals(16, snap.remainingDaysInMonth)
        assertEquals(100_000L, snap.todayDailyAllowanceVnd)
        assertEquals(48, snap.budgetSpentPercent)
    }

    @Test
    fun testOver100PercentDailyBattery_ShowsSavingsWarningInPauseAndPostTx() {
        val overspentState = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedCostsVnd = 1_800_000L,
            priorDaysPersonalSpentVnd = 0L,
            todayPersonalSpentVnd = 120_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 1,
            cycleLengthDays = 31
        )
        val overSnap = BudgetCalculator.computeSnapshot(overspentState)
        assertTrue(overSnap.isOverDailyLimit)
        assertTrue(overSnap.savingsAtRisk)

        val pauseMsg = BudgetCalculator.buildCognitivePauseMessage(overSnap)
        assertTrue(pauseMsg.contains("100%"))
        assertTrue(pauseMsg.contains("có thể không đủ cho mục tiêu tiết kiệm"))

        val tx = TransactionRecord(
            id = "tx-over",
            bankName = "MB Bank",
            packageName = "com.mbmobile",
            type = TransactionType.EXPENSE,
            amountVnd = 50_000L,
            note = "Mua do"
        )
        val postMsg = BudgetCalculator.buildPostTransactionMessage(tx, overSnap)
        assertTrue(postMsg.contains("Đã trừ -50.000đ"))
        assertTrue(postMsg.contains("có thể không đủ cho mục tiêu tiết kiệm"))

        val safeSnap = BudgetCalculator.computeSnapshot(overspentState.copy(todayPersonalSpentVnd = 20_000L))
        assertFalse(safeSnap.isOverDailyLimit)
        val safePost = BudgetCalculator.buildPostTransactionMessage(tx.copy(amountVnd = 20_000L), safeSnap)
        assertTrue(safePost.contains("Pin ngày còn"))
    }

    @Test
    fun testFormatDigitsWithDots() {
        assertEquals("", BudgetCalculator.formatDigitsWithDots(""))
        assertEquals("0", BudgetCalculator.formatDigitsWithDots("0"))
        assertEquals("500", BudgetCalculator.formatDigitsWithDots("500"))
        assertEquals("1.500", BudgetCalculator.formatDigitsWithDots("1500"))
        assertEquals("1.500.000", BudgetCalculator.formatDigitsWithDots("1500000"))
        assertEquals("100.000.000", BudgetCalculator.formatDigitsWithDots("100000000"))
    }

    @Test
    fun testRefill_CarriesLeftoverAndFlagsDebt() {
        // Case A: leftover positive -> carried over to next cycle, extraIncome reset to 0
        val withLeftover = MonthBudgetState(
            monthlyAllowanceVnd = 4_000_000L,
            fixedCostsVnd = 2_000_000L,
            cycleExtraIncomeVnd = 500_000L,
            priorDaysPersonalSpentVnd = 1_500_000L,
            todayPersonalSpentVnd = 100_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 31,
            cycleLengthDays = 31
        )
        // budgetAfterFixed = 2.500.000, spent = 1.600.000 -> leftover = 900.000
        val nextWithCarry = BudgetCalculator.rolloverToNewDay(withLeftover, newDayOfMonth = 1)
        assertEquals(900_000L, nextWithCarry.carryOverVnd)
        assertEquals(0L, nextWithCarry.pendingDebtVnd)
        assertTrue(nextWithCarry.needsRefillConfirmPrompt)
        assertEquals(0L, nextWithCarry.cycleExtraIncomeVnd)
        assertEquals(0L, nextWithCarry.priorDaysPersonalSpentVnd)

        // Verify 10% suggestion includes carry-over
        val nextSnap = BudgetCalculator.computeSnapshot(nextWithCarry)
        assertEquals(4_900_000L, nextSnap.cycleBudgetVnd)
        assertEquals(490_000L, nextSnap.suggestedTenPercentVnd)

        // Case B: overspent beyond budgetAfterFixed -> pendingDebt flagged, carryOver = 0
        val withDebt = MonthBudgetState(
            monthlyAllowanceVnd = 3_000_000L,
            fixedCostsVnd = 1_000_000L,
            priorDaysPersonalSpentVnd = 2_300_000L,
            todayPersonalSpentVnd = 200_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 31,
            cycleLengthDays = 31
        )
        // budgetAfterFixed = 2.000.000, totalSpent = 2.500.000 -> debt = 500.000
        val nextWithDebt = BudgetCalculator.rolloverToNewDay(withDebt, newDayOfMonth = 1)
        assertEquals(0L, nextWithDebt.carryOverVnd)
        assertEquals(500_000L, nextWithDebt.pendingDebtVnd)
        assertTrue(nextWithDebt.needsRefillConfirmPrompt)
    }

    @Test
    fun testMonthlyDebt_PercentAbove100AndDebtMessage() {
        val state = MonthBudgetState(
            monthlyAllowanceVnd = 3_000_000L,
            fixedCostsVnd = 1_000_000L,
            priorDaysPersonalSpentVnd = 2_500_000L,
            todayPersonalSpentVnd = 0L,
            budgetRefillDay = 1,
            currentDayOfMonth = 20,
            cycleLengthDays = 31
        )
        val snap = BudgetCalculator.computeSnapshot(state)
        assertEquals(125, snap.budgetSpentPercent)
        assertEquals(500_000L, snap.monthlyDebtVnd)
        assertTrue(snap.isInMonthlyDebt)

        val pauseMsg = BudgetCalculator.buildCognitivePauseMessage(snap)
        assertTrue(pauseMsg.contains("dư nợ"))
        assertTrue(pauseMsg.contains("500.000đ"))
    }

    @Test
    fun testStreak30_AutoActivatesPlusTrial7DaysThenResets() {
        val freeDay29 = MonthBudgetState(
            monthlyAllowanceVnd = 4_500_000L,
            fixedCostsVnd = 2_000_000L,
            safeStreakDays = 29,
            todayPersonalSpentVnd = 10_000L,
            budgetRefillDay = 1,
            currentDayOfMonth = 2,
            cycleLengthDays = 31,
            subscriptionTier = SubscriptionTier.FREE
        )
        val triggered = BudgetCalculator.rolloverToNewDay(freeDay29, newDayOfMonth = 3)
        assertEquals(30, triggered.safeStreakDays)
        assertEquals(7, triggered.plusTrialDaysRemaining)
        assertTrue(triggered.isPlusTrialActive)
        assertEquals(SubscriptionTier.PLUS, triggered.effectiveTier)
        assertTrue(triggered.effectiveTier.hasPlusFeatures)
        assertFalse(triggered.effectiveTier.hasProFeatures)
        assertEquals(SubscriptionTier.FREE, triggered.subscriptionTier)
        assertNotNull(triggered.lastRewardMessage)

        var current = triggered
        for (i in 1..7) {
            current = BudgetCalculator.rolloverToNewDay(
                current.copy(todayPersonalSpentVnd = 10_000L),
                newDayOfMonth = 3 + i
            )
        }
        assertEquals(0, current.plusTrialDaysRemaining)
        assertFalse(current.isPlusTrialActive)
        assertEquals(0, current.safeStreakDays)
        assertEquals(SubscriptionTier.FREE, current.effectiveTier)
        assertNotNull(current.lastRewardMessage)

        // PLUS user reaching streak 30 should NOT trigger free trial
        val plusDay29 = freeDay29.copy(subscriptionTier = SubscriptionTier.PLUS)
        val plusRolled = BudgetCalculator.rolloverToNewDay(plusDay29, newDayOfMonth = 3)
        assertEquals(0, plusRolled.plusTrialDaysRemaining)
        assertFalse(plusRolled.isPlusTrialActive)
        assertEquals(SubscriptionTier.PLUS, plusRolled.effectiveTier)
    }
}
