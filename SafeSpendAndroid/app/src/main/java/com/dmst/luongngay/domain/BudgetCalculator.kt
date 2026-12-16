package com.dmst.luongngay.domain

import com.dmst.luongngay.model.BatteryLevel
import com.dmst.luongngay.model.BudgetSnapshot
import com.dmst.luongngay.model.MonthBudgetState
import com.dmst.luongngay.model.SavingsGoal
import com.dmst.luongngay.model.TransactionRecord
import com.dmst.luongngay.model.TransactionType
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.max
import kotlin.math.roundToInt

object BudgetCalculator {

    private const val MIN_SAFE_FLOOR_VND = 10_000L
    private const val LARGE_ALLOWANCE_THRESHOLD_VND = 1_000_000L

    fun computeSnapshot(
        state: MonthBudgetState,
        savingsGoals: List<SavingsGoal> = emptyList()
    ): BudgetSnapshot {
        val cycleLength = max(1, state.cycleLengthDays)
        val refillDay = state.budgetRefillDay.coerceIn(1, cycleLength)
        val currentDay = state.currentDayOfMonth.coerceIn(1, cycleLength)

        val cycleDayElapsed = if (currentDay >= refillDay) {
            (currentDay - refillDay + 1).coerceIn(1, cycleLength)
        } else {
            (cycleLength - refillDay + currentDay + 1).coerceIn(1, cycleLength)
        }
        val remainingDaysIncludingToday = max(1, cycleLength - cycleDayElapsed + 1)

        val baseAfterFixed = max(0L, state.monthlyAllowanceVnd - state.totalFixedVnd)
        val suggestedTenPercent = (state.monthlyAllowanceVnd.coerceAtLeast(0L) * 10L) / 100L
        val appliedTenPercent = if (state.enableTenPercentSavings && state.subscriptionTier.hasPlusFeatures) {
            suggestedTenPercent
        } else {
            0L
        }
        val goalsReserve = if (state.subscriptionTier.hasProFeatures) {
            savingsGoals.sumOf { it.targetVnd.coerceAtLeast(0L) }
        } else {
            0L
        }
        val totalSavingsReserved = appliedTenPercent + goalsReserve

        val disposableMonthPool = max(0L, baseAfterFixed - totalSavingsReserved)
        val standardDaily = if (disposableMonthPool <= 0L) {
            0L
        } else {
            max(MIN_SAFE_FLOOR_VND, disposableMonthPool / cycleLength)
        }

        val remainingBeforeToday = max(0L, disposableMonthPool - state.priorDaysPersonalSpentVnd)
        val todayAllowance = if (remainingBeforeToday <= 0L) {
            0L
        } else {
            max(MIN_SAFE_FLOOR_VND, remainingBeforeToday / remainingDaysIncludingToday)
        }
        val todayRemaining = todayAllowance - state.todayPersonalSpentVnd

        val totalPersonalSpent = state.priorDaysPersonalSpentVnd + state.todayPersonalSpentVnd
        val netSpendableRemaining = disposableMonthPool - totalPersonalSpent
        val remainingMonthPool = max(0L, netSpendableRemaining)

        // Kiem tra ngan sach sau chi co dinh con lai co du cho tong muc tieu tiet kiem khong
        val remainingAfterFixedBeforeSavings = max(0L, baseAfterFixed - totalPersonalSpent)
        val savingsShortfall = max(0L, totalSavingsReserved - remainingAfterFixedBeforeSavings)

        val rawPercent = if (todayAllowance <= 0L) {
            0
        } else {
            ((todayRemaining.toDouble() / todayAllowance.toDouble()) * 100.0)
                .roundToInt()
                .coerceIn(0, 100)
        }

        val isOverDailyLimit = todayRemaining < 0L
        val level = when {
            isOverDailyLimit || rawPercent < 20 -> BatteryLevel.OVER_LIMIT
            rawPercent <= 50 -> BatteryLevel.CAUTION
            else -> BatteryLevel.SAFE
        }

        val timeElapsedPct = ((cycleDayElapsed.toDouble() / cycleLength.toDouble()) * 100.0)
            .roundToInt()
            .coerceIn(0, 100)
        val budgetSpentPct = if (disposableMonthPool <= 0L) {
            if (totalPersonalSpent > 0L) 100 else 0
        } else {
            ((totalPersonalSpent.toDouble() / disposableMonthPool.toDouble()) * 100.0)
                .roundToInt()
                .coerceIn(0, 100)
        }
        val burnRateWarning = budgetSpentPct > timeElapsedPct + 5 || netSpendableRemaining < 0L
        val savingsAtRisk = isOverDailyLimit ||
            savingsShortfall > 0L ||
            (totalSavingsReserved > 0L && burnRateWarning)

        return BudgetSnapshot(
            disposableMonthPoolVnd = disposableMonthPool,
            remainingMonthPoolVnd = remainingMonthPool,
            netSpendableRemainingVnd = netSpendableRemaining,
            remainingDaysInMonth = remainingDaysIncludingToday,
            cycleDayElapsed = cycleDayElapsed,
            cycleLengthDays = cycleLength,
            standardDailyAllowanceVnd = standardDaily,
            todayDailyAllowanceVnd = todayAllowance,
            todayRemainingVnd = todayRemaining,
            batteryPercent = rawPercent,
            batteryLevel = level,
            timeElapsedPercent = timeElapsedPct,
            budgetSpentPercent = budgetSpentPct,
            burnRateWarning = burnRateWarning,
            suggestedTenPercentVnd = suggestedTenPercent,
            appliedTenPercentSavingsVnd = appliedTenPercent,
            savingsGoalsTotalVnd = goalsReserve,
            totalSavingsReservedVnd = totalSavingsReserved,
            savingsShortfallVnd = savingsShortfall,
            isOverDailyLimit = isOverDailyLimit,
            savingsAtRisk = savingsAtRisk
        )
    }

    fun applyTransaction(
        state: MonthBudgetState,
        record: TransactionRecord
    ): Pair<MonthBudgetState, TransactionRecord> {
        return when (record.type) {
            TransactionType.INCOME -> {
                val updated = state.copy(
                    monthlyAllowanceVnd = state.monthlyAllowanceVnd + record.amountVnd,
                    needsAllowanceSetupPrompt = state.needsAllowanceSetupPrompt ||
                        record.amountVnd >= LARGE_ALLOWANCE_THRESHOLD_VND
                )
                updated to record
            }

            TransactionType.EXPENSE -> {
                val updated = state.copy(
                    todayPersonalSpentVnd = state.todayPersonalSpentVnd + record.amountVnd
                )
                updated to record
            }
        }
    }

    /**
     * Tu dong can bang ngan sach luc 00:00 ngay moi theo chu ky 31 ngay tinh tu ngay Refill.
     * Khi cham dung ngay Refill, chu ky moi bat dau va reset phan chi trong ky truoc ve 0.
     */
    fun rolloverToNewDay(
        state: MonthBudgetState,
        newDayOfMonth: Int = if (state.currentDayOfMonth >= state.cycleLengthDays) 1 else state.currentDayOfMonth + 1,
        savingsGoals: List<SavingsGoal> = emptyList()
    ): MonthBudgetState {
        val cycleLength = max(1, state.cycleLengthDays)
        val normalizedNewDay = newDayOfMonth.coerceIn(1, cycleLength)
        val refillDay = state.budgetRefillDay.coerceIn(1, cycleLength)

        val beforeSnapshot = computeSnapshot(state, savingsGoals)
        val delta = max(0L, state.todayPersonalSpentVnd - beforeSnapshot.todayDailyAllowanceVnd)

        if (normalizedNewDay == refillDay) {
            return state.copy(
                priorDaysPersonalSpentVnd = 0L,
                todayPersonalSpentVnd = 0L,
                currentDayOfMonth = normalizedNewDay,
                safeStreakDays = if (delta == 0L) state.safeStreakDays + 1 else 0,
                lastRecalibrationDeltaVnd = 0L,
                lastRecalibrationPerDayVnd = 0L
            )
        }

        val elapsedNew = if (normalizedNewDay >= refillDay) {
            (normalizedNewDay - refillDay + 1).coerceIn(1, cycleLength)
        } else {
            (cycleLength - refillDay + normalizedNewDay + 1).coerceIn(1, cycleLength)
        }
        val remainingDaysFromTomorrow = max(1, cycleLength - elapsedNew + 1)
        val perDayAdjustment = if (delta > 0L) max(1_000L, delta / remainingDaysFromTomorrow) else 0L

        return state.copy(
            priorDaysPersonalSpentVnd = state.priorDaysPersonalSpentVnd + state.todayPersonalSpentVnd,
            todayPersonalSpentVnd = 0L,
            currentDayOfMonth = normalizedNewDay,
            safeStreakDays = if (delta == 0L) state.safeStreakDays + 1 else 0,
            lastRecalibrationDeltaVnd = delta,
            lastRecalibrationPerDayVnd = perDayAdjustment
        )
    }

    fun buildCognitivePauseMessage(snapshot: BudgetSnapshot): String {
        return if (!snapshot.isOverDailyLimit) {
            "Pin ngày còn ${snapshot.batteryPercent}% (${formatVnd(snapshot.todayRemainingVnd)} / ${formatVnd(snapshot.todayDailyAllowanceVnd)}). Cân nhắc trước khi chuyển khoản nhé!"
        } else {
            "Bạn đã tiêu quá 100% pin ngày (vượt ${formatVnd(-snapshot.todayRemainingVnd)}) — có thể không đủ cho mục tiêu tiết kiệm!"
        }
    }

    fun buildPostTransactionMessage(record: TransactionRecord, snapshot: BudgetSnapshot): String {
        val actionLabel = if (record.type == TransactionType.INCOME) {
            "Đã cộng +${formatVnd(record.amountVnd)}"
        } else {
            "Đã trừ -${formatVnd(record.amountVnd)}"
        }
        val balanceText = if (!snapshot.isOverDailyLimit) {
            "Pin ngày còn ${snapshot.batteryPercent}% (${formatVnd(snapshot.todayRemainingVnd)} an toàn hôm nay)."
        } else {
            "Bạn đã tiêu quá 100% pin ngày (vượt ${formatVnd(-snapshot.todayRemainingVnd)}) — có thể không đủ cho mục tiêu tiết kiệm!"
        }
        return "$actionLabel • $balanceText"
    }

    fun formatDigitsWithDots(rawDigits: String): String {
        val digits = rawDigits.filter { it.isDigit() }
        if (digits.isEmpty()) return ""
        val sb = StringBuilder()
        var groupCount = 0
        for (i in digits.length - 1 downTo 0) {
            sb.append(digits[i])
            groupCount++
            if (groupCount == 3 && i > 0) {
                sb.append('.')
                groupCount = 0
            }
        }
        return sb.reverse().toString()
    }

    fun formatVnd(amount: Long): String {
        val formatter = NumberFormat.getInstance(Locale("vi", "VN"))
        return "${formatter.format(amount)}đ"
    }
}
