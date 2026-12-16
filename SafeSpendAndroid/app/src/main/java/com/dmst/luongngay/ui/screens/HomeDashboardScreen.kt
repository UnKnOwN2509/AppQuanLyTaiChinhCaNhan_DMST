package com.dmst.luongngay.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BatteryAlert
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.BatteryStd
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.WarningAmber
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
import androidx.compose.material3.Switch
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
import com.dmst.luongngay.model.BudgetSnapshot
import com.dmst.luongngay.model.SavingsGoal
import com.dmst.luongngay.ui.components.VndMoneyField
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
    onUpdateAllowance: (Long, Long, Long, Long, Int, Boolean, Long?) -> Unit,
    onUpdatePriorSpent: (Long) -> Unit,
    onDismissSetupPrompt: () -> Unit,
    onAddSavingsGoal: (String, Long) -> Unit,
    onDeleteSavingsGoal: (String) -> Unit,
    onNavigateToUpgrade: () -> Unit
) {
    var showBudgetDialog by remember { mutableStateOf(false) }
    var showPriorSpentDialog by remember { mutableStateOf(false) }
    var showAddGoalDialog by remember { mutableStateOf(false) }

    val snapshot = uiState.snapshot
    val budget = uiState.budgetState
    val isPlusOrPro = budget.subscriptionTier.hasPlusFeatures
    val isPro = budget.subscriptionTier.hasProFeatures

    val (accentColor, bgColor, statusText, batteryIcon) = when (snapshot.batteryLevel) {
        BatteryLevel.SAFE -> Quad(SafeGreen, SafeGreenBg, "AN TOÀN • PIN NGÀY ỔN ĐỊNH", Icons.Default.BatteryChargingFull)
        BatteryLevel.CAUTION -> Quad(CautionAmber, CautionAmberBg, "CẨN TRỌNG • CÂN NHẮC TRƯỚC KHI QUÉT QR", Icons.Default.BatteryStd)
        BatteryLevel.OVER_LIMIT -> Quad(SoftAlertOrange, SoftAlertOrangeBg, "VƯỢT PIN NGÀY • CẦN KIỂM SOÁT", Icons.Default.BatteryAlert)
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
                            text = "Phát hiện khoản trợ cấp / thu nhập lớn mới!",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E3A8A)
                        )
                        Text(
                            text = "Kiểm tra lại chi cố định, ngày Refill và khoản trích tiết kiệm để SafeSpend tính chính xác pin ngày cho chu kỳ mới.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF1E40AF)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { showBudgetDialog = true },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                            ) {
                                Text("Cập nhật ngân sách")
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

        // Khoi 1: Pin Tai Chinh Hang Ngay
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
                                .weight(1f, fill = false)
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
                                    color = animatedAccent,
                                    maxLines = 1
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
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
                                color = PrimaryBlue,
                                maxLines = 1,
                                softWrap = false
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
                            text = "Định mức hôm nay: ${BudgetCalculator.formatVnd(snapshot.todayDailyAllowanceVnd)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                    }

                    if (snapshot.totalSavingsReservedVnd > 0L) {
                        Text(
                            text = "Đã trừ trước cho tiết kiệm (10% + Hũ mục tiêu): ${BudgetCalculator.formatVnd(snapshot.totalSavingsReservedVnd)}/chu kỳ",
                            style = MaterialTheme.typography.labelSmall,
                            color = SafeGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                    } else {
                        Text(
                            text = "Đề xuất trích tiết kiệm 10%: ${BudgetCalculator.formatVnd(snapshot.suggestedTenPercentVnd)}/tháng",
                            style = MaterialTheme.typography.labelSmall,
                            color = PrimaryBlue
                        )
                    }

                    // Yeu cau #9: Vuot qua 100% pin ngay -> canh bao co the khong du cho muc tieu tiet kiem
                    if (snapshot.isOverDailyLimit) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(SoftAlertOrangeBg)
                                .padding(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(
                                    imageVector = Icons.Default.WarningAmber,
                                    contentDescription = null,
                                    tint = SoftAlertOrange,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                val shortfallSuffix = if (snapshot.savingsShortfallVnd > 0L) {
                                    " (đang thiếu hụt ${BudgetCalculator.formatVnd(snapshot.savingsShortfallVnd)})."
                                } else {
                                    "."
                                }
                                Text(
                                    text = "Cảnh báo: Bạn đã tiêu quá 100% pin ngày — có thể không đủ cho mục tiêu tiết kiệm$shortfallSuffix",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SoftAlertOrange
                                )
                            }
                        }
                    }

                    // 2 nut thao tac cot loi
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { showBudgetDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Ngân sách & Chu kỳ",
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }
                        OutlinedButton(
                            onClick = { showPriorSpentDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.History, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Đã chi trước đó",
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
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
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Tốc độ chi tiêu tháng (Burn-rate)",
                                fontWeight = FontWeight.Bold,
                                color = TextDark,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFEFF6FF))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "Ngày ${snapshot.cycleDayElapsed}/${snapshot.cycleLengthDays}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PrimaryBlue,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }

                        Text(
                            text = "Chu kỳ 31 ngày (nạp mới ngày ${budget.budgetRefillDay}) • Còn ${snapshot.remainingDaysInMonth} ngày",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )

                        ComparisonBar(
                            label = "Thời gian chu kỳ đã trôi qua",
                            percent = snapshot.timeElapsedPercent,
                            barColor = PrimaryBlue
                        )
                        ComparisonBar(
                            label = "Quỹ khả dụng đã tiêu",
                            percent = snapshot.budgetSpentPercent,
                            barColor = if (snapshot.burnRateWarning) SoftAlertOrange else SafeGreen
                        )

                        if (budget.priorDaysPersonalSpentVnd > 0L) {
                            Text(
                                text = "Đã trừ ${BudgetCalculator.formatVnd(budget.priorDaysPersonalSpentVnd)} chi trước đó khi nhập giữa chu kỳ.",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                        }

                        val burnAdvice = when {
                            snapshot.savingsShortfallVnd > 0L ->
                                "Bạn đã tiêu lẹm vào phần tiết kiệm mục tiêu (${BudgetCalculator.formatVnd(snapshot.savingsShortfallVnd)}) — có thể không đủ cho mục tiêu tiết kiệm!"
                            snapshot.burnRateWarning ->
                                "Bạn đang tiêu nhanh hơn tiến độ chu kỳ (${snapshot.budgetSpentPercent}% vs ${snapshot.timeElapsedPercent}%). Hãy giữ nhịp chậm lại để bảo vệ mục tiêu!"
                            else ->
                                "Nhịp chi tiêu ổn định! Quỹ khả dụng sau tiết kiệm còn ${BudgetCalculator.formatVnd(snapshot.remainingMonthPoolVnd)} cho ${snapshot.remainingDaysInMonth} ngày tới."
                        }
                        Text(
                            text = burnAdvice,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (snapshot.burnRateWarning || snapshot.savingsShortfallVnd > 0L) SoftAlertOrange else TextMuted
                        )
                    }
                }
            } else {
                LockedFeatureCard(
                    badge = "SafeSpend Plus",
                    title = "Burn-rate theo chu kỳ Refill & Tiết kiệm 10%",
                    description = "Theo dõi tốc độ chi tiêu theo ngày Refill (chu kỳ 31 ngày), tự động trích đề xuất 10% tiết kiệm và mở khóa Widget màn hình chính. Mở khóa với gói Plus (15.000đ/tháng).",
                    buttonLabel = "Mở khóa Plus",
                    accentColor = PrimaryBlue,
                    onClick = onNavigateToUpgrade
                )
            }
        }

        // Khoi 3: Hu tiet kiem muc tieu (Mo khoa o Pro tron doi — khong cong tien thu cong, dung de tru vao burnrate & canh bao)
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
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Savings, contentDescription = null, tint = SafeGreen, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Hũ tiết kiệm mục tiêu (Pro)", fontWeight = FontWeight.Bold, color = TextDark)
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            OutlinedButton(
                                onClick = { showAddGoalDialog = true },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Tạo hũ",
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }

                        if (uiState.savingsGoals.isEmpty()) {
                            Text(
                                text = "Chưa có hũ mục tiêu nào. Tạo hũ để hệ thống tự trừ sẵn vào ngân sách tháng và cảnh báo nếu bạn có nguy cơ tiêu vượt không đủ cho mục tiêu.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextMuted
                            )
                        } else {
                            Text(
                                text = "Tổng ${uiState.savingsGoals.size} hũ mục tiêu (${BudgetCalculator.formatVnd(snapshot.savingsGoalsTotalVnd)}) đang được trừ vào ngân sách khả dụng để giữ an toàn.",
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
                    snapshot = snapshot,
                    onDelete = { onDeleteSavingsGoal(goal.id) }
                )
            }
        } else {
            item {
                LockedFeatureCard(
                    badge = "SafeSpend Pro",
                    title = "Hũ tiết kiệm mục tiêu & Cảnh báo hụt quỹ",
                    description = "Đặt mục tiêu về quê, giáo trình, học phí để tự động trừ vào Burn-rate tháng và cảnh báo ngay khi chi tiêu có nguy cơ không đủ mục tiêu. Mở khóa vĩnh viễn với gói Pro (99.000đ).",
                    buttonLabel = "Mở khóa Pro",
                    accentColor = SafeGreen,
                    onClick = onNavigateToUpgrade
                )
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }

    if (showBudgetDialog) {
        BudgetCycleDialog(
            uiState = uiState,
            onDismiss = { showBudgetDialog = false },
            onNavigateToUpgrade = {
                showBudgetDialog = false
                onNavigateToUpgrade()
            },
            onSave = { allowance, rent, util, other, refillDay, enableTenPct ->
                onUpdateAllowance(allowance, rent, util, other, refillDay, enableTenPct, null)
                showBudgetDialog = false
            }
        )
    }

    if (showPriorSpentDialog) {
        PriorSpentDialog(
            uiState = uiState,
            onDismiss = { showPriorSpentDialog = false },
            onSave = { priorSpent ->
                onUpdatePriorSpent(priorSpent)
                showPriorSpentDialog = false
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
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFEFF6FF))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        maxLines = 1,
                        softWrap = false
                    )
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
    snapshot: BudgetSnapshot,
    onDelete: () -> Unit
) {
    val (statusLabel, statusColor, statusBg, statusMessage) = when {
        snapshot.savingsShortfallVnd > 0L -> Quad(
            "Nguy cơ thiếu hụt",
            SoftAlertOrange,
            SoftAlertOrangeBg,
            "Quỹ sau chi tiêu đang thiếu ${BudgetCalculator.formatVnd(snapshot.savingsShortfallVnd)} — có thể không đủ cho mục tiêu này!"
        )
        snapshot.isOverDailyLimit -> Quad(
            "Vượt pin ngày",
            SoftAlertOrange,
            SoftAlertOrangeBg,
            "Bạn đã tiêu quá 100% pin ngày — có thể không đủ cho mục tiêu tiết kiệm nếu tiếp tục chi!"
        )
        snapshot.burnRateWarning -> Quad(
            "Chi tiêu nhanh",
            CautionAmber,
            CautionAmberBg,
            "Tốc độ chi đang cao hơn tiến độ chu kỳ — nên giảm nhịp chi để giữ mục tiêu."
        )
        else -> Quad(
            "Đang bảo vệ",
            SafeGreen,
            SafeGreenBg,
            "Đã trừ sẵn vào ngân sách tháng & Burn-rate — quỹ hiện tại vẫn đủ cho mục tiêu."
        )
    }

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
                        text = "Mục tiêu: ${BudgetCalculator.formatVnd(goal.targetVnd)} / chu kỳ",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = SafeGreen
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(statusBg)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = statusLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = statusColor,
                        maxLines = 1,
                        softWrap = false
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.DeleteOutline, contentDescription = "Xóa hũ", tint = TextMuted)
                }
            }

            Text(
                text = statusMessage,
                style = MaterialTheme.typography.bodySmall,
                color = if (statusColor == SafeGreen) TextMuted else statusColor
            )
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
private fun BudgetCycleDialog(
    uiState: AppUiState,
    onDismiss: () -> Unit,
    onNavigateToUpgrade: () -> Unit,
    onSave: (Long, Long, Long, Long, Int, Boolean) -> Unit
) {
    val b = uiState.budgetState
    val isPlusOrPro = b.subscriptionTier.hasPlusFeatures
    var allowance by remember { mutableStateOf(b.monthlyAllowanceVnd.toString()) }
    var rent by remember { mutableStateOf(b.fixedRentVnd.toString()) }
    var utilities by remember { mutableStateOf(b.fixedUtilitiesVnd.toString()) }
    var other by remember { mutableStateOf(b.fixedOtherVnd.toString()) }
    var refillDay by remember { mutableStateOf(b.budgetRefillDay.toString()) }
    var enableTenPercent by remember { mutableStateOf(b.enableTenPercentSavings) }

    val allowanceVal = allowance.toLongOrNull() ?: b.monthlyAllowanceVnd
    val suggested10Pct = (allowanceVal.coerceAtLeast(0L) * 10L) / 100L

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ngân sách, Chu kỳ & Tiết kiệm 10%") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                VndMoneyField(
                    label = "Tổng ngân sách / trợ cấp tháng",
                    digitsValue = allowance,
                    onDigitsChange = { allowance = it },
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFEFF6FF))
                        .padding(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Đề xuất tiết kiệm 10%: ${BudgetCalculator.formatVnd(suggested10Pct)}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue
                                )
                                Text(
                                    text = if (isPlusOrPro) {
                                        "Bật để tự động trừ 10% khỏi quỹ chi tiêu tháng."
                                    } else {
                                        "Mở khóa trích tự động 10% với gói SafeSpend Plus."
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextMuted
                                )
                            }
                            if (isPlusOrPro) {
                                Switch(
                                    checked = enableTenPercent,
                                    onCheckedChange = { enableTenPercent = it }
                                )
                            }
                        }
                        if (!isPlusOrPro) {
                            OutlinedButton(
                                onClick = onNavigateToUpgrade,
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text("Mở khóa Plus", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }

                VndMoneyField(
                    label = "Tiền phòng trọ cố định",
                    digitsValue = rent,
                    onDigitsChange = { rent = it },
                    modifier = Modifier.fillMaxWidth()
                )
                VndMoneyField(
                    label = "Tiền điện, nước, mạng",
                    digitsValue = utilities,
                    onDigitsChange = { utilities = it },
                    modifier = Modifier.fillMaxWidth()
                )
                VndMoneyField(
                    label = "Chi cố định khác",
                    digitsValue = other,
                    onDigitsChange = { other = it },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = refillDay,
                    onValueChange = { input -> refillDay = input.filter { it.isDigit() }.take(2) },
                    label = { Text("Ngày nạp lại ngân sách (Refill 1–31)", style = MaterialTheme.typography.labelSmall) },
                    supportingText = { Text("Chu kỳ 31 ngày tính từ ngày Refill đến ngày này tháng sau.", style = MaterialTheme.typography.labelSmall) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(
                    allowanceVal,
                    rent.toLongOrNull() ?: b.fixedRentVnd,
                    utilities.toLongOrNull() ?: b.fixedUtilitiesVnd,
                    other.toLongOrNull() ?: b.fixedOtherVnd,
                    (refillDay.toIntOrNull() ?: b.budgetRefillDay).coerceIn(1, 31),
                    enableTenPercent
                )
            }) {
                Text("Lưu cài đặt")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

@Composable
private fun PriorSpentDialog(
    uiState: AppUiState,
    onDismiss: () -> Unit,
    onSave: (Long) -> Unit
) {
    val b = uiState.budgetState
    var priorSpent by remember { mutableStateOf(b.priorDaysPersonalSpentVnd.toString()) }
    val priorVal = priorSpent.toLongOrNull() ?: 0L
    val previewSnap = BudgetCalculator.computeSnapshot(
        b.copy(priorDaysPersonalSpentVnd = priorVal),
        uiState.savingsGoals
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Đã chi trước đó (Giữa tháng)") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Nếu bạn mới tải SafeSpend vào giữa chu kỳ và đã chi một số khoản mà app chưa thể đọc thông báo, hãy nhập tổng số tiền đó để Burn-rate và pin ngày tính đúng phần còn lại.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
                VndMoneyField(
                    label = "Tổng đã chi từ đầu chu kỳ đến hôm qua",
                    digitsValue = priorSpent,
                    onDigitsChange = { priorSpent = it },
                    modifier = Modifier.fillMaxWidth()
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(SafeGreenBg)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "• Quỹ còn lại cho ${previewSnap.remainingDaysInMonth} ngày tới: ${BudgetCalculator.formatVnd(previewSnap.remainingMonthPoolVnd)}\n" +
                            "• Định mức mới hôm nay: ${BudgetCalculator.formatVnd(previewSnap.todayDailyAllowanceVnd)}/ngày",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF166534)
                    )
                }
            }
        },
        confirmButton = {
            Button(onClick = { onSave(priorVal) }) {
                Text("Áp dụng")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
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
                Text(
                    text = "Số tiền mục tiêu sẽ tự động trừ khỏi ngân sách tháng khi tính Burn-rate và bật cảnh báo nếu bạn tiêu lẹm vào hũ.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Tên mục tiêu (VD: Vé xe về quê)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                VndMoneyField(
                    label = "Số tiền mục tiêu",
                    digitsValue = target,
                    onDigitsChange = { target = it },
                    modifier = Modifier.fillMaxWidth()
                )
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

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
