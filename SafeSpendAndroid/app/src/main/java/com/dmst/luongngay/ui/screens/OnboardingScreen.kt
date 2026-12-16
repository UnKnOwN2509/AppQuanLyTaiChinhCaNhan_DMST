package com.dmst.luongngay.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.dmst.luongngay.data.AppUiState
import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.ui.components.VndMoneyField
import com.dmst.luongngay.ui.theme.PrimaryBlue
import com.dmst.luongngay.ui.theme.SafeGreen
import com.dmst.luongngay.ui.theme.SafeGreenBg
import com.dmst.luongngay.ui.theme.TextDark
import com.dmst.luongngay.ui.theme.TextMuted
import com.dmst.luongngay.util.PermissionStatus

@Composable
fun OnboardingScreen(
    uiState: AppUiState,
    permissions: PermissionStatus,
    onRequestNotificationListener: () -> Unit,
    onRequestUsageStats: () -> Unit,
    onRequestPostNotification: () -> Unit,
    onRequestFloatingNotifSettings: () -> Unit,
    onRequestOverlayPermission: () -> Unit,
    onRequestBatteryOptimization: () -> Unit,
    onCompleteWithAllowance: (Long, Long, Long, Long, Int, Boolean, Long) -> Unit
) {
    var currentStep by remember { mutableIntStateOf(1) }

    val b = uiState.budgetState
    var allowanceText by remember { mutableStateOf(b.monthlyAllowanceVnd.toString()) }
    var rentText by remember { mutableStateOf(b.fixedRentVnd.toString()) }
    var utilitiesText by remember { mutableStateOf((b.fixedUtilitiesVnd + b.fixedOtherVnd).toString()) }
    var refillDayText by remember { mutableStateOf(b.budgetRefillDay.toString()) }
    var priorSpentText by remember { mutableStateOf(b.priorDaysPersonalSpentVnd.toString()) }
    var enableTenPercent by remember { mutableStateOf(b.enableTenPercentSavings) }

    val parsedAllowance = allowanceText.toLongOrNull() ?: b.monthlyAllowanceVnd
    val parsedRent = rentText.toLongOrNull() ?: 0L
    val parsedUtilities = utilitiesText.toLongOrNull() ?: 0L
    val parsedRefillDay = (refillDayText.toIntOrNull() ?: b.budgetRefillDay).coerceIn(1, 31)
    val parsedPriorSpent = priorSpentText.toLongOrNull() ?: 0L

    val previewState = b.copy(
        monthlyAllowanceVnd = parsedAllowance,
        fixedRentVnd = parsedRent,
        fixedUtilitiesVnd = parsedUtilities,
        fixedOtherVnd = 0L,
        budgetRefillDay = parsedRefillDay,
        enableTenPercentSavings = enableTenPercent,
        priorDaysPersonalSpentVnd = parsedPriorSpent
    )
    val previewSnapshot = BudgetCalculator.computeSnapshot(previewState, uiState.savingsGoals)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SafeGreenBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AccountBalanceWallet,
                    contentDescription = null,
                    tint = SafeGreen,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "SafeSpend • Pin Tài Chính Cá Nhân",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                Text(
                    text = if (currentStep == 1) {
                        "Bước 1/2: Cấp các quyền cần thiết"
                    } else {
                        "Bước 2/2: Ngân sách tháng, chu kỳ Refill & tiết kiệm"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = PrimaryBlue,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        LinearProgressIndicator(
            progress = { if (currentStep == 1) 0.5f else 1.0f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = SafeGreen,
            trackColor = Color(0xFFE2E8F0)
        )

        if (currentStep == 1) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SafeGreenBg)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = Color(0xFF14532D),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Xử lý 100% cục bộ trên máy, không quảng cáo và không gửi dữ liệu ra máy chủ: chỉ đọc biến động (+/- tiền) từ ngân hàng, tự động chặn OTP và tin nhắn riêng tư.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF166534)
                    )
                }
            }

            PermissionCard(
                icon = Icons.Default.NotificationsActive,
                title = "1. Đọc thông báo biến động số dư",
                description = "Tự động cập nhật thu/chi từ VCB, VietinBank, BIDV, Techcombank, MB, MoMo.",
                granted = permissions.notificationListenerGranted,
                buttonLabel = "Cấp quyền",
                onGrantClick = onRequestNotificationListener
            )

            PermissionCard(
                icon = Icons.Default.Visibility,
                title = "2. Nhận diện mở ứng dụng ngân hàng",
                description = "Kích hoạt Khoảng dừng nhận thức đúng lúc bạn mở app chuẩn bị quét QR.",
                granted = permissions.usageStatsGranted,
                buttonLabel = "Cấp quyền",
                onGrantClick = onRequestUsageStats
            )

            PermissionCard(
                icon = Icons.Default.NotificationsNone,
                title = "3. Thông báo nổi (Heads-up)",
                description = if (permissions.postNotificationGranted) {
                    "Đã bật gửi thông báo. Bấm Mở cài đặt nếu máy chưa bật 'Thông báo nổi / Banner'."
                } else {
                    "Cần cho phép hiển thị thông báo nổi ở mép trên khi mở app ngân hàng."
                },
                granted = permissions.postNotificationGranted && permissions.pauseChannelHighImportance,
                buttonLabel = if (permissions.postNotificationGranted) "Mở cài đặt" else "Cho phép",
                onGrantClick = {
                    if (!permissions.postNotificationGranted) {
                        onRequestPostNotification()
                    } else {
                        onRequestFloatingNotifSettings()
                    }
                }
            )

            PermissionCard(
                icon = Icons.Default.Layers,
                title = "4. Thẻ nổi ở mép trên (Khuyên dùng)",
                description = "Đảm bảo thẻ nhắc 2 nút luôn hiện rõ trên mọi dòng máy Android khi quét QR.",
                granted = permissions.overlayGranted,
                buttonLabel = "Cấp quyền",
                onGrantClick = onRequestOverlayPermission
            )

            PermissionCard(
                icon = Icons.Default.BatteryChargingFull,
                title = "5. Cho phép chạy nền không giới hạn pin",
                description = "Giữ dịch vụ theo dõi & Widget Pin tài chính luôn cập nhật ổn định.",
                granted = permissions.batteryOptimizationIgnored,
                buttonLabel = "Cấp quyền",
                onGrantClick = onRequestBatteryOptimization
            )

            Spacer(modifier = Modifier.height(4.dp))

            Button(
                onClick = { currentStep = 2 },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SafeGreen)
            ) {
                Text(
                    text = "Tiếp tục thiết lập mức chi tiêu",
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "Bạn luôn có thể bật hoặc chỉnh lại toàn bộ quyền bất kỳ lúc nào ở tab Cài đặt.",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        } else {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Chọn nhanh hoặc nhập ngân sách chu kỳ",
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val presets = listOf(
                            3_500_000L to "3,5 triệu",
                            4_500_000L to "4,5 triệu",
                            5_500_000L to "5,5 triệu"
                        )
                        presets.forEach { (amount, label) ->
                            val selected = allowanceText.toLongOrNull() == amount
                            if (selected) {
                                Button(
                                    onClick = {
                                        allowanceText = amount.toString()
                                        rentText = "1500000"
                                        utilitiesText = "500000"
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(label, style = MaterialTheme.typography.labelSmall)
                                }
                            } else {
                                OutlinedButton(
                                    onClick = {
                                        allowanceText = amount.toString()
                                        rentText = "1500000"
                                        utilitiesText = "500000"
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(label, style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }

                    VndMoneyField(
                        label = "Tổng ngân sách / trợ cấp tháng",
                        digitsValue = allowanceText,
                        onDigitsChange = { allowanceText = it },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFEFF6FF))
                            .padding(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Đề xuất trích tiết kiệm 10%: ${BudgetCalculator.formatVnd(previewSnapshot.suggestedTenPercentVnd)}/tháng",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue
                                )
                                Text(
                                    text = if (b.subscriptionTier.hasPlusFeatures) {
                                        "Bật để tự động trừ 10% khỏi định mức ngày & Burn-rate."
                                    } else {
                                        "Tự động trích 10% mở khóa ở gói SafeSpend Plus (có thể kích hoạt ở tab Nâng cấp)."
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextMuted
                                )
                            }
                            if (b.subscriptionTier.hasPlusFeatures) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Switch(
                                    checked = enableTenPercent,
                                    onCheckedChange = { enableTenPercent = it }
                                )
                            }
                        }
                    }

                    VndMoneyField(
                        label = "Tiền phòng trọ cố định",
                        digitsValue = rentText,
                        onDigitsChange = { rentText = it },
                        modifier = Modifier.fillMaxWidth()
                    )

                    VndMoneyField(
                        label = "Điện, nước, mạng & chi cố định khác",
                        digitsValue = utilitiesText,
                        onDigitsChange = { utilitiesText = it },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = refillDayText,
                        onValueChange = { input ->
                            val clean = input.filter { it.isDigit() }.take(2)
                            refillDayText = clean
                        },
                        label = { Text("Ngày nạp lại ngân sách (Refill) hàng tháng (1–31)", style = MaterialTheme.typography.labelSmall) },
                        supportingText = { Text("Dùng để tính chu kỳ Burn-rate 31 ngày tới ngày này tháng sau.", style = MaterialTheme.typography.labelSmall) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    VndMoneyField(
                        label = "Đã chi trước đó trong chu kỳ (nếu tải giữa tháng)",
                        digitsValue = priorSpentText,
                        onDigitsChange = { priorSpentText = it },
                        supportingText = "Nhập 0 nếu bạn bắt đầu từ đầu kỳ; nếu đã tiêu trước khi tải app, hệ thống sẽ trừ vào phần còn lại.",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SafeGreenBg)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Pin ngày an toàn dự kiến hôm nay",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF14532D)
                    )
                    Text(
                        text = "${BudgetCalculator.formatVnd(previewSnapshot.todayDailyAllowanceVnd)} / ngày",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = SafeGreen
                    )
                    Text(
                        text = "Chu kỳ 31 ngày (từ ngày $parsedRefillDay) • Ngày ${previewSnapshot.cycleDayElapsed}/31 • Còn ${previewSnapshot.remainingDaysInMonth} ngày",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF166534)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { currentStep = 1 },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Quay lại")
                }
                Button(
                    onClick = {
                        onCompleteWithAllowance(
                            parsedAllowance,
                            parsedRent,
                            parsedUtilities,
                            0L,
                            parsedRefillDay,
                            enableTenPercent,
                            parsedPriorSpent
                        )
                    },
                    modifier = Modifier
                        .weight(2f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SafeGreen)
                ) {
                    Text("Hoàn tất & Bắt đầu", fontWeight = FontWeight.Bold)
                }
            }

            TextButton(
                onClick = {
                    onCompleteWithAllowance(
                        b.monthlyAllowanceVnd,
                        b.fixedRentVnd,
                        b.fixedUtilitiesVnd,
                        b.fixedOtherVnd,
                        b.budgetRefillDay,
                        b.enableTenPercentSavings,
                        b.priorDaysPersonalSpentVnd
                    )
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Bỏ qua, giữ mức mặc định", color = TextMuted)
            }
        }
    }
}

@Composable
private fun PermissionCard(
    icon: ImageVector,
    title: String,
    description: String,
    granted: Boolean,
    buttonLabel: String,
    onGrantClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (granted) SafeGreen else PrimaryBlue,
                modifier = Modifier.size(26.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyMedium, color = TextDark)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = description, style = MaterialTheme.typography.bodySmall, color = TextMuted)
            }
            Spacer(modifier = Modifier.width(8.dp))
            if (granted) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Đã cấp",
                    tint = SafeGreen
                )
            } else {
                OutlinedButton(
                    onClick = onGrantClick,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(buttonLabel, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}
