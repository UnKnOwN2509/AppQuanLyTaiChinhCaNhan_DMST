package com.dmst.luongngay.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BatteryAlert
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.BatteryStd
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.dmst.luongngay.data.AppUiState
import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.model.BatteryLevel
import com.dmst.luongngay.model.SavingsGoal
import com.dmst.luongngay.ui.theme.CautionAmber
import com.dmst.luongngay.ui.theme.CautionAmberBg
import com.dmst.luongngay.ui.theme.PrimaryBlue
import com.dmst.luongngay.ui.theme.SafeGreen
import com.dmst.luongngay.ui.theme.SafeGreenBg
import com.dmst.luongngay.ui.theme.SoftAlertOrange
import com.dmst.luongngay.ui.theme.SoftAlertOrangeBg
import com.dmst.luongngay.ui.theme.TextDark
import com.dmst.luongngay.ui.theme.TextMuted

@Composable
fun HomeDashboardScreen(
    uiState: AppUiState,
    onUpdateAllowance: (Long, Long, Long, Long, Long) -> Unit,
    onDismissSetupPrompt: () -> Unit,
    onAddSavingsGoal: (String, Long) -> Unit,
    onContributeToGoal: (String, Long) -> Unit,
    onDeleteSavingsGoal: (String) -> Unit,
    onNavigateToUpgrade: () -> Unit
) {
    var showBudgetDialog by remember { mutableStateOf(false) }
    var showDailyQuotaDialog by remember { mutableStateOf(false) }
    var showAddGoalDialog by remember { mutableStateOf(false) }

    val snapshot = uiState.snapshot
    val budget = uiState.budgetState
    val isPlusOrPro = budget.subscriptionTier.hasPlusFeatures
    val isPro = budget.subscriptionTier.hasProFeatures

    val (accentColor, bgColor, statusText, batteryIcon) = when (snapshot.batteryLevel) {
        BatteryLevel.SAFE -> Quad(SafeGreen, SafeGreenBg, "AN TOÀN • CHI TIÊU THOẢI MÁI", Icons.Default.BatteryChargingFull)
        BatteryLevel.CAUTION -> Quad(CautionAmber, CautionAmberBg, "CẨN TRỌNG • CÂN NHẮC TRƯỚC KHI QUÉT QR", Icons.Default.BatteryStd)
        BatteryLevel.OVER_LIMIT -> Quad(SoftAlertOrange, SoftAlertOrangeBg, "VƯỢT NGƯỠNG • ĐÃ TỰ SAN SẺ NHẸ", Icons.Default.BatteryAlert)
    }
    val animatedAccent by animateColorAsState(targetValue = accentColor, label = "batteryAccent")
    val animatedBg by animateColorAsState(targetValue = bgColor, label = "batteryBg")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Spacer(modifier = Modifier.height(6.dp)) }

        if (budget.needsAllowanceSetupPrompt) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFDBEAFE))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Phát hiện khoản trợ cấp mới!",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E3A8A)
                        )
                        Text(
                            text = "Tách ngay tiền trọ, điện nước để SafeSpend tính lại định mức ăn tiêu an toàn mỗi ngày.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF1E40AF)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { showBudgetDialog = true },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                            ) {
                                Text("Tách chi cố định")
                            }
                            TextButton(onClick = onDismissSetupPrompt) {
                                Text("Để sau")
                            }
                        }
                    }
                }
            }
        }

        if (!uiState.lastMorningMessage.isNullOrBlank()) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CautionAmberBg)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Tổng kết sáng nay (Tự cân bằng)",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF92400E)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = uiState.lastMorningMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF78350F)
                        )
                    }
                }
            }
        }

        // Pin Tai Chinh Hero Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(animatedBg)
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = batteryIcon,
                                    contentDescription = null,
                                    tint = animatedAccent,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = statusText,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = animatedAccent
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFEFF6FF))
                                .padding(horizontal = 8.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "Chuỗi ${budget.safeStreakDays} ngày",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }
                    }

                    Text(
                        text = "Hôm nay bạn có thể tiêu an toàn:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )

                    val displayAmount = if (snapshot.todayRemainingVnd >= 0L) {
                        BudgetCalculator.formatVnd(snapshot.todayRemainingVnd)
                    } else {
                        "Vượt ${BudgetCalculator.formatVnd(-snapshot.todayRemainingVnd)}"
                    }
                    Text(
                        text = displayAmount,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (snapshot.todayRemainingVnd >= 0L) TextDark else animatedAccent
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Restaurant,
                            contentDescription = null,
                            tint = animatedAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "~ ${BudgetCalculator.formatMeals(snapshot.mealEquivalent)} suất cơm cuối tháng (${BudgetCalculator.formatVnd(budget.mealUnitPriceVnd)}/suất)",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted
                        )
                    }

                    LinearProgressIndicator(
                        progress = { snapshot.batteryPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        color = animatedAccent,
                        trackColor = Color(0xFFE2E8F0)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Pin ngày: ${snapshot.batteryPercent}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                        Text(
                            text = "Định mức ngày: ${BudgetCalculator.formatVnd(snapshot.todayDailyAllowanceVnd)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                    }

                    // 2 nut thao tac cot loi de hieu, de tuong tac
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { showBudgetDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Ngân sách tháng", style = MaterialTheme.typography.labelMedium)
                        }
                        OutlinedButton(
                            onClick = { showDailyQuotaDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Calculate, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Định mức ngày", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
        }

        // Khoi 2: Thong ke Burn-rate (Mo khoa o Plus / Pro)
        item {
            if (isPlusOrPro) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Tốc độ chi tiêu tháng (Burn-rate)",
                                fontWeight = FontWeight.Bold,
                                color = TextDark
                            )
                            Text(
                                text = "Ngày ${budget.currentDayOfMonth}/${budget.totalDaysInMonth}",
                                style = MaterialTheme.typography.labelMedium,
                                color = PrimaryBlue,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        ComparisonBar(
                            label = "Thời gian đã trôi qua",
                            percent = snapshot.timeElapsedPercent,
                            barColor = PrimaryBlue
                        )
                        ComparisonBar(
                            label = "Ngân sách khả dụng đã tiêu",
                            percent = snapshot.budgetSpentPercent,
                            barColor = if (snapshot.burnRateWarning) SoftAlertOrange else SafeGreen
                        )

                        val burnAdvice = if (snapshot.burnRateWarning) {
                            "Bạn đang tiêu nhanh hơn tiến độ tháng (${snapshot.budgetSpentPercent}% vs ${snapshot.timeElapsedPercent}%). Hãy giữ nhịp chậm lại vài ngày nhé!"
                        } else {
                            "Nhịp chi tiêu ổn định! Quỹ khả dụng còn ${BudgetCalculator.formatVnd(snapshot.remainingMonthPoolVnd)} cho ${snapshot.remainingDaysInMonth} ngày tới."
                        }
                        Text(
                            text = burnAdvice,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (snapshot.burnRateWarning) SoftAlertOrange else TextMuted
                        )
                    }
                }
            } else {
                LockedFeatureCard(
                    badge = "SafeSpend Plus",
                    title = "Thống kê tốc độ chi tiêu tháng (Burn-rate)",
                    description = "Theo dõi tỷ lệ tiêu tiền theo tiến độ ngày trong tháng để tránh hụt tiền tuần cuối. Mở khóa với gói Plus (15.000đ/tháng).",
                    buttonLabel = "Mở khóa Plus",
                    accentColor = PrimaryBlue,
                    onClick = onNavigateToUpgrade
                )
            }
        }

        // Khoi 3: Hu tiet kiem muc tieu (Mo khoa o Pro tron doi)
        if (isPro) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Savings, contentDescription = null, tint = SafeGreen, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Hũ tiết kiệm mục tiêu (Pro)", fontWeight = FontWeight.Bold, color = TextDark)
                            }
                            OutlinedButton(onClick = { showAddGoalDialog = true }, shape = RoundedCornerShape(10.dp)) {
                                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Tạo hũ", style = MaterialTheme.typography.labelSmall)
                            }
                        }

                        if (uiState.savingsGoals.isEmpty()) {
                            Text(
                                text = "Chưa có hũ tiết kiệm nào. Hãy tạo hũ cho mục tiêu về quê, mua giáo trình hoặc dự phòng cuối tháng.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextMuted
                            )
                        }
                    }
                }
            }

            items(uiState.savingsGoals, key = { it.id }) { goal ->
                SavingsGoalCard(
                    goal = goal,
                    onAdd50k = { onContributeToGoal(goal.id, 50_000L) },
                    onAdd100k = { onContributeToGoal(goal.id, 100_000L) },
                    onDelete = { onDeleteSavingsGoal(goal.id) }
                )
            }
        } else {
            item {
                LockedFeatureCard(
                    badge = "SafeSpend Pro",
                    title = "Hũ tiết kiệm mục tiêu",
                    description = "Tách quỹ riêng cho mục tiêu về quê, giáo trình, học phí và theo dõi tiến độ tích lũy. Mở khóa vĩnh viễn với gói Pro (99.000đ).",
                    buttonLabel = "Mở khóa Pro",
                    accentColor = SafeGreen,
                    onClick = onNavigateToUpgrade
                )
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }

    if (showBudgetDialog) {
        AllowanceSettingsDialog(
            uiState = uiState,
            onDismiss = { showBudgetDialog = false },
            onSave = { allowance, rent, util, other, meal ->
                onUpdateAllowance(allowance, rent, util, other, meal)
                showBudgetDialog = false
            }
        )
    }

    if (showDailyQuotaDialog) {
        DailyQuotaDialog(
            uiState = uiState,
            onDismiss = { showDailyQuotaDialog = false },
            onSaveMealPrice = { newMeal ->
                onUpdateAllowance(
                    budget.monthlyAllowanceVnd,
                    budget.fixedRentVnd,
                    budget.fixedUtilitiesVnd,
                    budget.fixedOtherVnd,
                    newMeal
                )
                showDailyQuotaDialog = false
            }
        )
    }

    if (showAddGoalDialog) {
        AddSavingsGoalDialog(
            onDismiss = { showAddGoalDialog = false },
            onAdd = { name, target ->
                onAddSavingsGoal(name, target)
                showAddGoalDialog = false
            }
        )
    }
}

@Composable
private fun LockedFeatureCard(
    badge: String,
    title: String,
    description: String,
    buttonLabel: String,
    accentColor: Color,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = accentColor, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = title, fontWeight = FontWeight.Bold, color = TextDark, style = MaterialTheme.typography.bodyMedium)
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFEFF6FF))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(text = badge, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = accentColor)
                }
            }
            Text(text = description, style = MaterialTheme.typography.bodySmall, color = TextMuted)
            OutlinedButton(
                onClick = onClick,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(buttonLabel, color = accentColor, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SavingsGoalCard(
    goal: SavingsGoal,
    onAdd50k: () -> Unit,
    onAdd100k: () -> Unit,
    onDelete: () -> Unit
) {
    val pct = ((goal.savedVnd.toDouble() / goal.targetVnd.coerceAtLeast(1L).toDouble()) * 100.0)
        .toInt()
        .coerceIn(0, 100)
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = goal.name, fontWeight = FontWeight.Bold, color = TextDark)
                    Text(
                        text = "${BudgetCalculator.formatVnd(goal.savedVnd)} / ${BudgetCalculator.formatVnd(goal.targetVnd)} ($pct%)",
                        style = MaterialTheme.typography.bodySmall,
                        color = SafeGreen
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.DeleteOutline, contentDescription = "Xóa hũ", tint = TextMuted)
                }
            }
            LinearProgressIndicator(
                progress = { pct / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = SafeGreen,
                trackColor = Color(0xFFE2E8F0)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onAdd50k, modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) {
                    Text("+50k", style = MaterialTheme.typography.labelSmall)
                }
                Button(
                    onClick = onAdd100k,
                    colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("+100k", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
private fun ComparisonBar(label: String, percent: Int, barColor: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = label, style = MaterialTheme.typography.bodySmall, color = TextMuted)
            Text(text = "$percent%", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = barColor)
        }
        LinearProgressIndicator(
            progress = { percent / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = barColor,
            trackColor = Color(0xFFE2E8F0)
        )
    }
}

@Composable
private fun AllowanceSettingsDialog(
    uiState: AppUiState,
    onDismiss: () -> Unit,
    onSave: (Long, Long, Long, Long, Long) -> Unit
) {
    val b = uiState.budgetState
    var allowance by remember { mutableStateOf(b.monthlyAllowanceVnd.toString()) }
    var rent by remember { mutableStateOf(b.fixedRentVnd.toString()) }
    var utilities by remember { mutableStateOf(b.fixedUtilitiesVnd.toString()) }
    var other by remember { mutableStateOf(b.fixedOtherVnd.toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ngân sách tháng & Chi cố định") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                NumericField("Tổng ngân sách / trợ cấp tháng (đ)", allowance) { allowance = it }
                NumericField("Tiền phòng trọ cố định (đ)", rent) { rent = it }
                NumericField("Tiền điện, nước, mạng (đ)", utilities) { utilities = it }
                NumericField("Chi cố định khác (đ)", other) { other = it }
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(
                    allowance.toLongOrNull() ?: b.monthlyAllowanceVnd,
                    rent.toLongOrNull() ?: b.fixedRentVnd,
                    utilities.toLongOrNull() ?: b.fixedUtilitiesVnd,
                    other.toLongOrNull() ?: b.fixedOtherVnd,
                    b.mealUnitPriceVnd
                )
            }) {
                Text("Lưu ngân sách")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

@Composable
private fun DailyQuotaDialog(
    uiState: AppUiState,
    onDismiss: () -> Unit,
    onSaveMealPrice: (Long) -> Unit
) {
    val b = uiState.budgetState
    val s = uiState.snapshot
    var meal by remember { mutableStateOf(b.mealUnitPriceVnd.toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Chi tiết định mức ngày") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "• Quỹ khả dụng tháng: ${BudgetCalculator.formatVnd(s.disposableMonthPoolVnd)} (sau khi trừ ${BudgetCalculator.formatVnd(b.totalFixedVnd)} chi cố định)\n" +
                        "• Quỹ còn từ hôm nay (${s.remainingDaysInMonth} ngày): ${BudgetCalculator.formatVnd(s.remainingMonthPoolVnd + b.todayPersonalSpentVnd)}\n" +
                        "• Định mức chuẩn hôm nay: ${BudgetCalculator.formatVnd(s.todayDailyAllowanceVnd)}/ngày",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextDark
                )
                NumericField("Đơn vị quy đổi 1 suất cơm (đ)", meal) { meal = it }
            }
        },
        confirmButton = {
            Button(onClick = {
                onSaveMealPrice((meal.toLongOrNull() ?: b.mealUnitPriceVnd).coerceAtLeast(5_000L))
            }) {
                Text("Cập nhật")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Đóng") }
        }
    )
}

@Composable
private fun AddSavingsGoalDialog(
    onDismiss: () -> Unit,
    onAdd: (String, Long) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("500000") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tạo hũ tiết kiệm mục tiêu") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Tên mục tiêu (VD: Vé xe về quê)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                NumericField("Số tiền mục tiêu (đ)", target) { target = it }
            }
        },
        confirmButton = {
            Button(onClick = {
                val targetVal = target.toLongOrNull() ?: 0L
                if (name.isNotBlank() && targetVal > 0L) {
                    onAdd(name, targetVal)
                }
            }) {
                Text("Tạo hũ")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

@Composable
private fun NumericField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = { input -> onValueChange(input.filter { it.isDigit() }) },
        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
