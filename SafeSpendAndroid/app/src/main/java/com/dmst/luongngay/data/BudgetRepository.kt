package com.dmst.luongngay.data

import android.content.Context
import android.content.SharedPreferences
import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.domain.NotificationParser
import com.dmst.luongngay.domain.ParseResult
import com.dmst.luongngay.model.BankAppConfig
import com.dmst.luongngay.model.BudgetSnapshot
import com.dmst.luongngay.model.MonthBudgetState
import com.dmst.luongngay.model.SavingsGoal
import com.dmst.luongngay.model.SubscriptionTier
import com.dmst.luongngay.model.TransactionRecord
import com.dmst.luongngay.model.TransactionStatus
import com.dmst.luongngay.model.TransactionType
import com.dmst.luongngay.notification.CognitivePauseNotifier
import com.dmst.luongngay.service.BankAppMonitorService
import com.dmst.luongngay.widget.FinancialBatteryWidgetProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID

data class AppUiState(
    val budgetState: MonthBudgetState = defaultFreshBudgetState(),
    val snapshot: BudgetSnapshot = BudgetCalculator.computeSnapshot(defaultFreshBudgetState()),
    val transactions: List<TransactionRecord> = emptyList(),
    val savingsGoals: List<SavingsGoal> = emptyList(),
    val bankApps: List<BankAppConfig> = NotificationParser.defaultBankApps,
    val lastMorningMessage: String? = null
)

fun defaultFreshBudgetState(): MonthBudgetState {
    val cal = Calendar.getInstance()
    val dayOfMonth = cal.get(Calendar.DAY_OF_MONTH).coerceAtLeast(1)
    val totalDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH).coerceAtLeast(28)
    return MonthBudgetState(
        currentDayOfMonth = dayOfMonth,
        totalDaysInMonth = totalDays
    )
}

class BudgetRepository private constructor(private val appContext: Context) {

    private val prefs: SharedPreferences =
        appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow(loadInitialState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    @Synchronized
    fun updateState(transform: (AppUiState) -> AppUiState) {
        val next = transform(_uiState.value)
        val recomputed = next.copy(
            snapshot = BudgetCalculator.computeSnapshot(next.budgetState)
        )
        _uiState.value = recomputed
        persistState(recomputed)
        FinancialBatteryWidgetProvider.refreshAll(appContext)
    }

    fun completeOnboarding() {
        updateState { current ->
            current.copy(budgetState = current.budgetState.copy(onboardingCompleted = true))
        }
    }

    fun updateAllowanceSettings(
        monthlyAllowance: Long,
        fixedRent: Long,
        fixedUtilities: Long,
        fixedOther: Long,
        mealPrice: Long
    ) {
        updateState { current ->
            current.copy(
                budgetState = current.budgetState.copy(
                    monthlyAllowanceVnd = monthlyAllowance.coerceAtLeast(0L),
                    fixedRentVnd = fixedRent.coerceAtLeast(0L),
                    fixedUtilitiesVnd = fixedUtilities.coerceAtLeast(0L),
                    fixedOtherVnd = fixedOther.coerceAtLeast(0L),
                    mealUnitPriceVnd = mealPrice.coerceAtLeast(5_000L),
                    needsAllowanceSetupPrompt = false
                )
            )
        }
    }

    fun dismissSetupPrompt() {
        updateState { current ->
            current.copy(budgetState = current.budgetState.copy(needsAllowanceSetupPrompt = false))
        }
    }

    fun setMonitorEnabled(enabled: Boolean) {
        updateState { current ->
            current.copy(budgetState = current.budgetState.copy(monitorEnabled = enabled))
        }
    }

    fun setPostTransactionNotifEnabled(enabled: Boolean) {
        updateState { current ->
            current.copy(budgetState = current.budgetState.copy(postTransactionNotifEnabled = enabled))
        }
    }

    fun setSubscriptionTier(tier: SubscriptionTier) {
        updateState { current ->
            current.copy(budgetState = current.budgetState.copy(subscriptionTier = tier))
        }
    }

    fun toggleBankApp(packageName: String) {
        updateState { current ->
            val updatedBanks = current.bankApps.map {
                if (it.packageName == packageName) it.copy(enabled = !it.enabled) else it
            }
            current.copy(bankApps = updatedBanks)
        }
    }

    fun activateCooldown(minutes: Int = 10) {
        val until = System.currentTimeMillis() + minutes * 60_000L
        updateState { current ->
            current.copy(
                budgetState = current.budgetState.copy(cooldownUntilMillis = until)
            )
        }
    }

    fun clearCooldown() {
        updateState { current ->
            current.copy(budgetState = current.budgetState.copy(cooldownUntilMillis = 0L))
        }
    }

    fun addManualTransaction(
        type: TransactionType,
        amountVnd: Long,
        note: String,
        isSplitBill: Boolean = false
    ): TransactionRecord {
        val cleanAmount = amountVnd.coerceAtLeast(1_000L)
        val cleanNote = note.trim().ifBlank {
            if (type == TransactionType.INCOME) "Thu nhập tiền mặt" else "Chi tiêu tiền mặt"
        }
        val allowSplit = isSplitBill &&
            type == TransactionType.EXPENSE &&
            _uiState.value.budgetState.subscriptionTier.hasPlusFeatures

        val baseRecord = TransactionRecord(
            id = UUID.randomUUID().toString(),
            bankName = "Tiền mặt / Thủ công",
            packageName = "manual",
            type = type,
            amountVnd = cleanAmount,
            note = cleanNote
        )

        var finalCreated = baseRecord
        updateState { current ->
            val stateForApply = if (allowSplit) {
                current.budgetState.copy(nextExpenseIsSplitBill = true)
            } else {
                current.budgetState
            }
            val (newBudgetState, appliedRecord) = BudgetCalculator.applyTransaction(stateForApply, baseRecord)
            finalCreated = appliedRecord
            current.copy(
                budgetState = newBudgetState,
                transactions = listOf(appliedRecord) + current.transactions
            )
        }
        return finalCreated
    }

    /**
     * Khi nguoi dung bam [Tra ho / Chia tien] tren thong bao noi luc mo app ngan hang (Plus/Pro):
     * - Neu vua co giao dich chi trong 2 phut gan day: chuyen ngay giao dich do sang Cho hoan tien 24h.
     * - Dong thoi bat co cho giao dich sap toi (neu chua quet QR xong) de tam treo 24h.
     */
    fun markNextOrRecentAsSplitBill(): Boolean {
        if (!_uiState.value.budgetState.subscriptionTier.hasPlusFeatures) return false
        val now = System.currentTimeMillis()
        var convertedExisting = false
        updateState { current ->
            val recentIdx = current.transactions.indexOfFirst {
                it.type == TransactionType.EXPENSE &&
                    it.status == TransactionStatus.PERSONAL &&
                    (now - it.timestampMillis) <= 120_000L
            }
            if (recentIdx >= 0) {
                convertedExisting = true
                val target = current.transactions[recentIdx]
                val updatedList = current.transactions.toMutableList().apply {
                    this[recentIdx] = target.copy(
                        status = TransactionStatus.PENDING_SPLIT,
                        splitExpiresAtMillis = now + 24L * 60L * 60L * 1000L
                    )
                }
                current.copy(
                    budgetState = current.budgetState.copy(
                        todayPersonalSpentVnd = (current.budgetState.todayPersonalSpentVnd - target.amountVnd)
                            .coerceAtLeast(0L),
                        nextExpenseIsSplitBill = false
                    ),
                    transactions = updatedList
                )
            } else {
                current.copy(
                    budgetState = current.budgetState.copy(nextExpenseIsSplitBill = true)
                )
            }
        }
        return convertedExisting
    }

    fun settlePendingSplit(transactionId: String, reimbursed: Boolean) {
        updateState { current ->
            val target = current.transactions.firstOrNull { it.id == transactionId } ?: return@updateState current
            if (target.status != TransactionStatus.PENDING_SPLIT) return@updateState current

            val newStatus = if (reimbursed) TransactionStatus.SETTLED_SPLIT else TransactionStatus.PERSONAL
            val updatedList = current.transactions.map {
                if (it.id == transactionId) it.copy(status = newStatus) else it
            }
            val addedSpent = if (reimbursed) 0L else target.amountVnd
            current.copy(
                budgetState = current.budgetState.copy(
                    todayPersonalSpentVnd = current.budgetState.todayPersonalSpentVnd + addedSpent
                ),
                transactions = updatedList
            )
        }
    }

    fun addSavingsGoal(name: String, targetVnd: Long) {
        val cleanName = name.trim()
        if (cleanName.isBlank() || targetVnd <= 0L) return
        val goal = SavingsGoal(
            id = UUID.randomUUID().toString(),
            name = cleanName,
            targetVnd = targetVnd,
            savedVnd = 0L
        )
        updateState { current ->
            current.copy(savingsGoals = current.savingsGoals + goal)
        }
    }

    fun contributeToGoal(goalId: String, amountVnd: Long) {
        if (amountVnd <= 0L) return
        updateState { current ->
            val updatedGoals = current.savingsGoals.map { goal ->
                if (goal.id == goalId) {
                    goal.copy(savedVnd = (goal.savedVnd + amountVnd).coerceAtMost(goal.targetVnd))
                } else {
                    goal
                }
            }
            current.copy(savingsGoals = updatedGoals)
        }
    }

    fun deleteSavingsGoal(goalId: String) {
        updateState { current ->
            current.copy(savingsGoals = current.savingsGoals.filterNot { it.id == goalId })
        }
    }

    fun processIncomingNotification(packageName: String, title: String, body: String): ParseResult {
        val result = NotificationParser.parse(packageName, title, body, _uiState.value.bankApps)
        if (result is ParseResult.ValidTransaction) {
            updateState { current ->
                val stateToApply = if (current.budgetState.subscriptionTier.hasPlusFeatures) {
                    current.budgetState
                } else {
                    current.budgetState.copy(nextExpenseIsSplitBill = false)
                }
                val (newBudgetState, finalRecord) =
                    BudgetCalculator.applyTransaction(stateToApply, result.record)
                current.copy(
                    budgetState = newBudgetState,
                    transactions = listOf(finalRecord) + current.transactions
                )
            }
        }
        return result
    }

    fun simulateMidnightRollover(): String? {
        var morningMsg: String? = null
        updateState { current ->
            val nextDay = if (current.budgetState.currentDayOfMonth < current.budgetState.totalDaysInMonth) {
                current.budgetState.currentDayOfMonth + 1
            } else {
                1
            }
            val rolled = BudgetCalculator.rolloverToNewDay(current.budgetState, nextDay)
            morningMsg = if (rolled.lastRecalibrationDeltaVnd > 0L) {
                "Hôm qua bạn đã tiêu vượt ${BudgetCalculator.formatVnd(rolled.lastRecalibrationDeltaVnd)}, " +
                    "SafeSpend đã chia đều mức điều chỉnh nhẹ ${BudgetCalculator.formatVnd(rolled.lastRecalibrationPerDayVnd)}/ngày " +
                    "cho các ngày còn lại để bạn vẫn đủ chi tiêu cuối tháng."
            } else {
                "Chúc mừng! Hôm qua bạn giữ chi tiêu trong ngưỡng an toàn. Pin tài chính hôm nay đã được nạp đầy!"
            }
            current.copy(
                budgetState = rolled,
                lastMorningMessage = morningMsg
            )
        }
        return morningMsg
    }

    @Synchronized
    fun resetAllDataToFreshInstall(context: Context) {
        BankAppMonitorService.stop(context)
        CognitivePauseNotifier.cancelAll(context)
        prefs.edit().clear().commit()
        val freshBudget = defaultFreshBudgetState()
        val freshState = AppUiState(
            budgetState = freshBudget,
            snapshot = BudgetCalculator.computeSnapshot(freshBudget),
            transactions = emptyList(),
            savingsGoals = emptyList(),
            bankApps = NotificationParser.defaultBankApps,
            lastMorningMessage = null
        )
        _uiState.value = freshState
        FinancialBatteryWidgetProvider.refreshAll(appContext)
    }

    fun buildCsvExportReport(): String {
        val state = _uiState.value
        val snap = state.snapshot
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return buildString {
            appendLine("SafeSpend - Báo cáo chi tiêu cá nhân (Xuất cục bộ)")
            appendLine("Gói hiện tại,${state.budgetState.subscriptionTier.displayName}")
            appendLine("Ngân sách tháng,${state.budgetState.monthlyAllowanceVnd}")
            appendLine("Chi cố định tháng,${state.budgetState.totalFixedVnd}")
            appendLine("Định mức hôm nay,${snap.todayDailyAllowanceVnd}")
            appendLine("Còn lại an toàn hôm nay,${snap.todayRemainingVnd}")
            appendLine()
            appendLine("Thời gian,Nguồn,Loại,Số tiền (VND),Trạng thái,Ghi chú")
            state.transactions.forEach { tx ->
                val timeStr = sdf.format(Date(tx.timestampMillis))
                val typeStr = if (tx.type == TransactionType.INCOME) "Thu nhập" else "Chi tiêu"
                val statusStr = when (tx.status) {
                    TransactionStatus.PERSONAL -> "Cá nhân"
                    TransactionStatus.PENDING_SPLIT -> "Chờ hoàn 24h"
                    TransactionStatus.SETTLED_SPLIT -> "Đã hoàn"
                }
                val safeNote = tx.note.replace(",", ";")
                appendLine("$timeStr,${tx.bankName},$typeStr,${tx.amountVnd},$statusStr,$safeNote")
            }
        }
    }

    private fun loadInitialState(): AppUiState {
        val raw = prefs.getString(KEY_STATE_JSON, null)
        if (raw.isNullOrBlank()) {
            return AppUiState()
        }
        return try {
            val root = JSONObject(raw)
            val b = root.getJSONObject("budget")
            val freshDefaults = defaultFreshBudgetState()
            val tierName = b.optString("subscriptionTier", SubscriptionTier.FREE.name)
            val parsedTier = runCatching { SubscriptionTier.valueOf(tierName) }.getOrDefault(SubscriptionTier.FREE)

            val budget = MonthBudgetState(
                monthlyAllowanceVnd = b.optLong("monthlyAllowanceVnd", freshDefaults.monthlyAllowanceVnd),
                fixedRentVnd = b.optLong("fixedRentVnd", freshDefaults.fixedRentVnd),
                fixedUtilitiesVnd = b.optLong("fixedUtilitiesVnd", freshDefaults.fixedUtilitiesVnd),
                fixedOtherVnd = b.optLong("fixedOtherVnd", freshDefaults.fixedOtherVnd),
                mealUnitPriceVnd = b.optLong("mealUnitPriceVnd", freshDefaults.mealUnitPriceVnd),
                priorDaysPersonalSpentVnd = b.optLong("priorDaysPersonalSpentVnd", 0L),
                todayPersonalSpentVnd = b.optLong("todayPersonalSpentVnd", 0L),
                currentDayOfMonth = b.optInt("currentDayOfMonth", freshDefaults.currentDayOfMonth),
                totalDaysInMonth = b.optInt("totalDaysInMonth", freshDefaults.totalDaysInMonth),
                safeStreakDays = b.optInt("safeStreakDays", 0),
                lastRecalibrationDeltaVnd = b.optLong("lastRecalibrationDeltaVnd", 0L),
                lastRecalibrationPerDayVnd = b.optLong("lastRecalibrationPerDayVnd", 0L),
                needsAllowanceSetupPrompt = b.optBoolean("needsAllowanceSetupPrompt", false),
                cooldownUntilMillis = b.optLong("cooldownUntilMillis", 0L),
                nextExpenseIsSplitBill = b.optBoolean("nextExpenseIsSplitBill", false),
                onboardingCompleted = b.optBoolean("onboardingCompleted", false),
                monitorEnabled = b.optBoolean("monitorEnabled", true),
                postTransactionNotifEnabled = b.optBoolean("postTransactionNotifEnabled", true),
                subscriptionTier = parsedTier
            )

            val txArr = root.optJSONArray("transactions") ?: JSONArray()
            val txs = (0 until txArr.length()).map { i ->
                val o = txArr.getJSONObject(i)
                TransactionRecord(
                    id = o.getString("id"),
                    bankName = o.getString("bankName"),
                    packageName = o.getString("packageName"),
                    type = TransactionType.valueOf(o.getString("type")),
                    amountVnd = o.getLong("amountVnd"),
                    note = o.getString("note"),
                    status = TransactionStatus.valueOf(o.getString("status")),
                    timestampMillis = o.getLong("timestampMillis"),
                    splitExpiresAtMillis = if (o.has("splitExpiresAtMillis") && !o.isNull("splitExpiresAtMillis")) {
                        o.getLong("splitExpiresAtMillis")
                    } else null
                )
            }

            val goalsArr = root.optJSONArray("savingsGoals") ?: JSONArray()
            val goals = (0 until goalsArr.length()).map { i ->
                val o = goalsArr.getJSONObject(i)
                SavingsGoal(
                    id = o.getString("id"),
                    name = o.getString("name"),
                    targetVnd = o.getLong("targetVnd"),
                    savedVnd = o.optLong("savedVnd", 0L)
                )
            }

            val banksArr = root.optJSONArray("bankApps")
            val savedEnabledMap = if (banksArr != null && banksArr.length() > 0) {
                (0 until banksArr.length()).associate { i ->
                    val o = banksArr.getJSONObject(i)
                    o.getString("packageName") to o.getBoolean("enabled")
                }
            } else {
                emptyMap()
            }
            val banks = NotificationParser.defaultBankApps.map { defaultBank ->
                defaultBank.copy(enabled = savedEnabledMap[defaultBank.packageName] ?: defaultBank.enabled)
            }

            AppUiState(
                budgetState = budget,
                snapshot = BudgetCalculator.computeSnapshot(budget),
                transactions = txs,
                savingsGoals = goals,
                bankApps = banks,
                lastMorningMessage = root.optString("lastMorningMessage", "").ifBlank { null }
            )
        } catch (_: Exception) {
            AppUiState()
        }
    }

    private fun persistState(state: AppUiState) {
        val root = JSONObject()
        val b = state.budgetState
        root.put("budget", JSONObject().apply {
            put("monthlyAllowanceVnd", b.monthlyAllowanceVnd)
            put("fixedRentVnd", b.fixedRentVnd)
            put("fixedUtilitiesVnd", b.fixedUtilitiesVnd)
            put("fixedOtherVnd", b.fixedOtherVnd)
            put("mealUnitPriceVnd", b.mealUnitPriceVnd)
            put("priorDaysPersonalSpentVnd", b.priorDaysPersonalSpentVnd)
            put("todayPersonalSpentVnd", b.todayPersonalSpentVnd)
            put("currentDayOfMonth", b.currentDayOfMonth)
            put("totalDaysInMonth", b.totalDaysInMonth)
            put("safeStreakDays", b.safeStreakDays)
            put("lastRecalibrationDeltaVnd", b.lastRecalibrationDeltaVnd)
            put("lastRecalibrationPerDayVnd", b.lastRecalibrationPerDayVnd)
            put("needsAllowanceSetupPrompt", b.needsAllowanceSetupPrompt)
            put("cooldownUntilMillis", b.cooldownUntilMillis)
            put("nextExpenseIsSplitBill", b.nextExpenseIsSplitBill)
            put("onboardingCompleted", b.onboardingCompleted)
            put("monitorEnabled", b.monitorEnabled)
            put("postTransactionNotifEnabled", b.postTransactionNotifEnabled)
            put("subscriptionTier", b.subscriptionTier.name)
        })
        root.put("transactions", JSONArray().apply {
            state.transactions.take(100).forEach { tx ->
                put(JSONObject().apply {
                    put("id", tx.id)
                    put("bankName", tx.bankName)
                    put("packageName", tx.packageName)
                    put("type", tx.type.name)
                    put("amountVnd", tx.amountVnd)
                    put("note", tx.note)
                    put("status", tx.status.name)
                    put("timestampMillis", tx.timestampMillis)
                    if (tx.splitExpiresAtMillis != null) {
                        put("splitExpiresAtMillis", tx.splitExpiresAtMillis)
                    }
                })
            }
        })
        root.put("savingsGoals", JSONArray().apply {
            state.savingsGoals.forEach { goal ->
                put(JSONObject().apply {
                    put("id", goal.id)
                    put("name", goal.name)
                    put("targetVnd", goal.targetVnd)
                    put("savedVnd", goal.savedVnd)
                })
            }
        })
        root.put("bankApps", JSONArray().apply {
            state.bankApps.forEach { bank ->
                put(JSONObject().apply {
                    put("packageName", bank.packageName)
                    put("displayName", bank.displayName)
                    put("enabled", bank.enabled)
                })
            }
        })
        if (state.lastMorningMessage != null) {
            root.put("lastMorningMessage", state.lastMorningMessage)
        }
        prefs.edit().putString(KEY_STATE_JSON, root.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "safespend_dmst_prefs"
        private const val KEY_STATE_JSON = "app_ui_state_v2"

        @Volatile
        private var instance: BudgetRepository? = null

        fun getInstance(context: Context): BudgetRepository {
            return instance ?: synchronized(this) {
                instance ?: BudgetRepository(context.applicationContext).also { instance = it }
            }
        }
    }
}
