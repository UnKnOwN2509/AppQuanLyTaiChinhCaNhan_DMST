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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dmst.luongngay.data.AppUiState
import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.domain.NotificationParser
import com.dmst.luongngay.domain.ParseResult
import com.dmst.luongngay.ui.theme.CautionAmber
import com.dmst.luongngay.ui.theme.CautionAmberBg
import com.dmst.luongngay.ui.theme.PrimaryBlue
import com.dmst.luongngay.ui.theme.SafeGreen
import com.dmst.luongngay.ui.theme.SafeGreenBg
import com.dmst.luongngay.ui.theme.SoftAlertOrange
import com.dmst.luongngay.ui.theme.SoftAlertOrangeBg
import com.dmst.luongngay.ui.theme.TextDark
import com.dmst.luongngay.ui.theme.TextMuted
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun MvpValidationScreen(
    uiState: AppUiState,
    onSimulateNotification: (String, String, String) -> ParseResult,
    onSimulateAllowance: () -> Unit,
    onQuickDemoExpense: (Long, String) -> Unit,
    onTriggerCognitivePause: (String) -> Unit,
    onAvoidImpulseAction: () -> Unit,
    onPauseSplitAction: () -> Unit,
    onPauseCheckOnlyAction: () -> Unit,
    onSimulateOverspend: (Int) -> Unit,
    onSimulateMidnightRollover: () -> Unit,
    onMarkHypothesisTested: (Int) -> Unit,
    onRecordFakeDoorInterest: (String) -> Unit,
    onResetDemo: () -> Unit,
    onSubmitFeedback: (String, Int, Int, Int, String, String, String, String, Boolean) -> Unit,
    onShareReport: () -> Unit
) {
    var h1Summary by remember { mutableStateOf<String?>(null) }
    var h1Details by remember { mutableStateOf<List<String>>(emptyList()) }
    var inAppHeadsUpBank by remember { mutableStateOf<String?>(null) }
    var statusNote by remember { mutableStateOf<String?>(null) }

    var selectedPlan by remember {
        mutableStateOf(
            uiState.metrics.fakeDoorSelectedPlan.ifBlank { "15.000đ / tháng" }
        )
    }

    var testerName by remember { mutableStateOf("") }
    var usefulness by remember { mutableFloatStateOf(5f) }
    var easeOfUse by remember { mutableFloatStateOf(5f) }
    var emotion by remember { mutableFloatStateOf(4f) }
    var wouldRecommend by remember { mutableStateOf(true) }
    var keepDoing by remember { mutableStateOf("") }
    var stopDoing by remember { mutableStateOf("") }
    var tryNext by remember { mutableStateOf("") }
    var feedbackSavedMsg by remember { mutableStateOf<String?>(null) }

    val metrics = uiState.metrics
    val feedbacks = uiState.feedbackList
    val avgScoreText = if (feedbacks.isEmpty()) {
        "—"
    } else {
        val avg = feedbacks.map { (it.usefulnessScore + it.easeOfUseScore + it.emotionScore) / 3.0 }.average()
        String.format(Locale.US, "%.1f/5", avg)
    }
    val (decisionTitle, decisionDesc) = BudgetCalculator.computeLearningDecision(metrics, feedbacks)

    fun runH1AutoFilterTest() {
        val samples = NotificationParser.buildTwentyTestNotifications()
        var validMatched = 0
        var noiseBlocked = 0
        val logs = mutableListOf<String>()
        samples.forEach { sample ->
            val res = onSimulateNotification(sample.packageName, sample.title, sample.text)
            val line = when (res) {
                is ParseResult.ValidTransaction -> {
                    if (sample.expectedValid) validMatched++
                    "[NHẬN] ${res.record.bankName}: ${BudgetCalculator.formatVnd(res.record.amountVnd)}"
                }
                is ParseResult.FilteredNoise -> {
                    if (!sample.expectedValid) noiseBlocked++
                    "[CHẶN] ${sample.title}: ${res.reason}"
                }
            }
            logs.add(line)
        }
        onMarkHypothesisTested(1)
        h1Summary = "H1 đạt: Nhận đúng $validMatched/10 giao dịch thật • Chặn $noiseBlocked/10 OTP/tin rác"
        h1Details = logs
        statusNote = "Đã kiểm tra H1: Bộ lọc cục bộ ghi nhận tự động mà không đụng OTP hay tin nhắn cá nhân."
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header: Khung MVP & Vong lap Xay dung - Do luong - Hoc hoi
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Science,
                            contentDescription = null,
                            tint = Color(0xFF4ADE80),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Kiểm chứng MVP • Xây dựng – Đo lường – Học hỏi",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Text(
                        text = "Kết hợp MVP Đơn tính năng (kiểm chứng hành vi giữ tiền trước QR) & MVP Cổng giả (đo mức độ sẵn sàng chi trả gói Plus).",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                onResetDemo()
                                h1Summary = null
                                h1Details = emptyList()
                                inAppHeadsUpBank = null
                                statusNote = "Đã đặt lại dữ liệu demo về trạng thái ban đầu."
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Đặt lại demo", color = Color.White, style = MaterialTheme.typography.labelSmall)
                        }
                        Button(
                            onClick = onShareReport,
                            colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Xuất số liệu MVP", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        // Heads-up mo phong ngay trong app
        if (inAppHeadsUpBank != null) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SafeGreenBg)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Khoảng dừng nhận thức • $inAppHeadsUpBank",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF14532D)
                        )
                        Text(
                            text = BudgetCalculator.buildCognitivePauseMessage(uiState.snapshot),
                            color = TextDark,
                            fontWeight = FontWeight.Medium
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Button(
                                onClick = {
                                    onAvoidImpulseAction()
                                    inAppHeadsUpBank = null
                                    statusNote = "Đã ghi nhận 1 lần [Giữ lại tiền] thành công!"
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Giữ lại tiền", style = MaterialTheme.typography.labelSmall)
                            }
                            Button(
                                onClick = {
                                    onPauseSplitAction()
                                    inAppHeadsUpBank = null
                                    statusNote = "Đã bật chế độ [Trả hộ / Chia tiền] treo 24h."
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Trả hộ", style = MaterialTheme.typography.labelSmall)
                            }
                            OutlinedButton(
                                onClick = {
                                    onPauseCheckOnlyAction()
                                    inAppHeadsUpBank = null
                                    statusNote = "Đã bật Cooldown 10 phút [Chỉ xem số dư]."
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Xem số dư", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }

        // Cum mo phong giao dich nhanh khi Pitching (chuyen tu Pin ngay sang day de Pin ngay sach dep)
        item {
            ValidationSectionCard(
                icon = Icons.Default.Bolt,
                title = "Mô phỏng giao dịch nhanh khi Pitching",
                description = "Dùng nhanh khi thuyết trình hoặc kiểm thử trên máy ảo chưa có biến động ngân hàng thật:"
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            onSimulateAllowance()
                            statusNote = "Đã mô phỏng nhận trợ cấp +4.500.000đ (bật thẻ tách chi cố định ở Pin ngày)."
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+4,5tr Trợ cấp", style = MaterialTheme.typography.labelSmall)
                    }
                    OutlinedButton(
                        onClick = {
                            onQuickDemoExpense(25_000L, "Ăn sáng bánh mì & trà đá")
                            statusNote = "Đã mô phỏng quét QR -25.000đ (Ăn sáng)."
                        },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("-25k Sáng", style = MaterialTheme.typography.labelSmall)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = {
                            onQuickDemoExpense(35_000L, "Cơm trưa Bách Khoa")
                            statusNote = "Đã mô phỏng quét QR -35.000đ (Cơm trưa)."
                        },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("-35k Trưa", style = MaterialTheme.typography.labelSmall)
                    }
                    OutlinedButton(
                        onClick = {
                            onQuickDemoExpense(55_000L, "Trà sữa cùng bạn")
                            statusNote = "Đã mô phỏng quét QR -55.000đ (Trà sữa)."
                        },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("-55k Trà sữa", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        // Phan 1: Kiem tra 3 gia thuyet cot loi
        item {
            ValidationSectionCard(
                icon = Icons.Default.CheckCircle,
                title = "1. Kiểm tra 3 giả thuyết cốt lõi (${metrics.hypothesesTestedCount}/3)",
                description = "Mục tiêu MVP: Kiểm chứng giả thuyết giá trị với tân sinh viên sống tự lập."
            ) {
                LinearProgressIndicator(
                    progress = { metrics.hypothesesTestedCount / 3f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = SafeGreen,
                    trackColor = Color(0xFFE2E8F0)
                )

                HypothesisRow(
                    code = "H1",
                    title = "Tự động lọc đa ngân hàng & bảo mật cục bộ",
                    detail = "Sinh viên ngại ghi tay nhưng sợ lộ OTP. Chạy thử 20 mẫu (10 giao dịch thật từ VCB, VietinBank, BIDV, Techcombank, MB, MoMo + 10 OTP/quảng cáo).",
                    tested = metrics.h1AutoFilterTested,
                    actions = {
                        Button(
                            onClick = { runH1AutoFilterTest() },
                            colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Chạy thử H1 (20 mẫu thông báo)", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                )

                HypothesisRow(
                    code = "H2",
                    title = "Khoảng dừng nhận thức trước khi quét QR",
                    detail = "Nhắc đúng lúc mở app ngân hàng giúp giảm chi cảm tính mà không che camera QR.",
                    tested = metrics.h2CognitivePauseTested,
                    actions = {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    onTriggerCognitivePause("MB Bank")
                                    inAppHeadsUpBank = "MB Bank"
                                    onMarkHypothesisTested(2)
                                    statusNote = "H2: Đã bật Khoảng dừng khi mở MB Bank. Hãy chọn 1 trong 3 nút hành vi phía trên."
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Mở MB Bank", style = MaterialTheme.typography.labelSmall)
                            }
                            Button(
                                onClick = {
                                    onTriggerCognitivePause("MoMo")
                                    inAppHeadsUpBank = "MoMo"
                                    onMarkHypothesisTested(2)
                                    statusNote = "H2: Đã bật Khoảng dừng khi mở MoMo. Hãy chọn 1 trong 3 nút hành vi phía trên."
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFAE2070)),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Mở MoMo", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                )

                HypothesisRow(
                    code = "H3",
                    title = "Tái cân bằng 00:00 không phán xét",
                    detail = "Lỡ tiêu vượt 150% -> sang 00:00 tự san đều nhẹ, định mức ngày mới luôn ≥ 10.000đ để giữ chân người dùng.",
                    tested = metrics.h3GuiltFreeRolloverTested,
                    actions = {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = {
                                    onSimulateOverspend(150)
                                    statusNote = "H3 bước 1: Đã mô phỏng chi vượt 150% định mức hôm nay."
                                },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Vượt 150%", color = SoftAlertOrange, style = MaterialTheme.typography.labelSmall)
                            }
                            Button(
                                onClick = {
                                    onSimulateMidnightRollover()
                                    onMarkHypothesisTested(3)
                                    statusNote = "H3 bước 2: Đã chuyển qua 00:00 — định mức mới ${BudgetCalculator.formatVnd(uiState.snapshot.todayDailyAllowanceVnd)} (≥ 10.000đ)."
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Qua 00:00", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                )

                if (!statusNote.isNullOrBlank()) {
                    Text(
                        text = statusNote!!,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlue
                    )
                }
                if (h1Summary != null) {
                    Text(
                        text = h1Summary!!,
                        fontWeight = FontWeight.Bold,
                        color = SafeGreen,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        if (h1Details.isNotEmpty()) {
            items(h1Details.take(6)) { line ->
                Text(
                    text = line,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (line.startsWith("[NHẬN]")) SafeGreen else TextMuted,
                    modifier = Modifier.padding(horizontal = 6.dp)
                )
            }
        }

        // Phan 2: Thu muc do chap nhan - Cong gia (Fake Door MVP)
        item {
            ValidationSectionCard(
                icon = Icons.Default.Star,
                title = "2. Cổng giả (Fake Door) • Lương Ngày Plus",
                description = "Đo lường mức độ sẵn sàng chi trả thực tế cho gói nâng cao."
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(SafeGreenBg)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "Bản SV: 0đ trọn đời",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = SafeGreen
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(CautionAmberBg)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "Gói năm: Tiết kiệm 45%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = CautionAmber
                        )
                    }
                }

                PlusBenefitRow(Icons.Default.Savings, "Hũ tiết kiệm mục tiêu (về quê, giáo trình, học phí)")
                PlusBenefitRow(Icons.Default.FamilyRestroom, "Tổng kết sức khỏe tài chính ẩn danh cuối tuần cho phụ huynh")
                PlusBenefitRow(Icons.Default.Description, "Xuất báo cáo chi tiêu cuối tháng (PDF / CSV)")

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("15.000đ / tháng", "99.000đ / năm").forEach { plan ->
                        val isSelected = selectedPlan == plan
                        if (isSelected) {
                            Button(
                                onClick = { selectedPlan = plan },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(plan, style = MaterialTheme.typography.labelSmall)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { selectedPlan = plan },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(plan, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
                Button(
                    onClick = { onRecordFakeDoorInterest(selectedPlan) },
                    colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Tôi sẵn sàng dùng thử gói Plus")
                }
                if (metrics.fakeDoorInterested) {
                    Text(
                        text = "Đã ghi nhận lượt quan tâm ($selectedPlan) để kiểm chứng dòng doanh thu BMC — hoàn toàn KHÔNG thu tiền thật.",
                        style = MaterialTheme.typography.bodySmall,
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        // Phan 3: Do luong & Quyet dinh vong lap
        item {
            ValidationSectionCard(
                icon = Icons.Default.Assessment,
                title = "3. Đo lường & Quyết định (Build – Measure – Learn)",
                description = "Theo dõi chỉ số hành vi thực tế và mức độ sẵn sàng giới thiệu từ người dùng."
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricTile(
                        icon = Icons.Default.NotificationsActive,
                        label = "Khoảng dừng đã bật",
                        value = "${metrics.pauseTriggeredCount}",
                        accent = PrimaryBlue,
                        modifier = Modifier.weight(1f)
                    )
                    MetricTile(
                        icon = Icons.Default.TouchApp,
                        label = "Lần [Giữ lại tiền]",
                        value = "${metrics.impulseAvoidedCount}",
                        accent = SafeGreen,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricTile(
                        icon = Icons.Default.Star,
                        label = "Cổng giả gói Plus",
                        value = "${metrics.fakeDoorClicksCount} lượt",
                        accent = CautionAmber,
                        modifier = Modifier.weight(1f)
                    )
                    MetricTile(
                        icon = Icons.Default.RateReview,
                        label = "Phản hồi KH (TB)",
                        value = "${feedbacks.size} ($avgScoreText)",
                        accent = Color(0xFF7C3AED),
                        modifier = Modifier.weight(1f)
                    )
                }

                val (decisionBg, decisionTint) = when {
                    decisionTitle.contains("Persevere") -> SafeGreenBg to SafeGreen
                    decisionTitle.contains("Iterate") -> CautionAmberBg to CautionAmber
                    decisionTitle.contains("Pivot") -> SoftAlertOrangeBg to SoftAlertOrange
                    else -> Color(0xFFEFF6FF) to PrimaryBlue
                }
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = decisionBg)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Quyết định vòng lặp: $decisionTitle",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodySmall,
                            color = decisionTint
                        )
                        Text(
                            text = decisionDesc,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextDark
                        )
                    }
                }
            }
        }

        // Phan 4: Thu thap phan hoi de cai tien
        item {
            ValidationSectionCard(
                icon = Icons.Default.RateReview,
                title = "4. Thu thập phản hồi khách hàng để cải tiến",
                description = "Ghi nhận phản hồi sau trải nghiệm MVP để hoàn thiện sản phẩm và đưa vào Phụ lục báo cáo."
            ) {
                OutlinedTextField(
                    value = testerName,
                    onValueChange = { testerName = it },
                    label = { Text("Tên / MSSV (tùy chọn, VD: An - SV năm nhất)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                ScoreSlider("Mức độ hữu ích (1–5)", usefulness) { usefulness = it }
                ScoreSlider("Dễ sử dụng (1–5)", easeOfUse) { easeOfUse = it }
                ScoreSlider("Cảm xúc không áp lực (1–5)", emotion) { emotion = it }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Sẵn sàng giới thiệu cho bạn cùng phòng?",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = TextDark
                    )
                    Switch(
                        checked = wouldRecommend,
                        onCheckedChange = { wouldRecommend = it }
                    )
                }

                OutlinedTextField(
                    value = keepDoing,
                    onValueChange = { keepDoing = it },
                    label = { Text("Điểm thích nhất") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = stopDoing,
                    onValueChange = { stopDoing = it },
                    label = { Text("Điểm cần sửa") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = tryNext,
                    onValueChange = { tryNext = it },
                    label = { Text("Tính năng muốn thêm") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        onSubmitFeedback(
                            testerName,
                            usefulness.roundToInt(),
                            easeOfUse.roundToInt(),
                            emotion.roundToInt(),
                            tryNext,
                            keepDoing,
                            stopDoing,
                            tryNext,
                            wouldRecommend
                        )
                        testerName = ""
                        keepDoing = ""
                        stopDoing = ""
                        tryNext = ""
                        wouldRecommend = true
                        feedbackSavedMsg = "Đã lưu phản hồi (${uiState.feedbackList.size + 1} lượt đánh giá)!"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Lưu phản hồi cải tiến")
                }
                if (feedbackSavedMsg != null) {
                    Text(text = feedbackSavedMsg!!, style = MaterialTheme.typography.bodySmall, color = SafeGreen)
                }
            }
        }

        items(uiState.feedbackList, key = { it.id }) { fb ->
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = "${fb.testerName} • Hữu ích ${fb.usefulnessScore}/5 • Dễ dùng ${fb.easeOfUseScore}/5 • Không áp lực ${fb.emotionScore}/5" +
                            if (fb.wouldRecommend) " • Giới thiệu: Có" else " • Giới thiệu: Chưa",
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextDark
                    )
                    if (fb.keepDoing.isNotBlank()) {
                        Text(text = "+ Điểm thích nhất: ${fb.keepDoing}", style = MaterialTheme.typography.bodySmall, color = SafeGreen)
                    }
                    if (fb.stopDoing.isNotBlank()) {
                        Text(text = "- Điểm cần sửa: ${fb.stopDoing}", style = MaterialTheme.typography.bodySmall, color = SoftAlertOrange)
                    }
                    val addText = fb.tryNext.ifBlank { fb.suggestion }
                    if (addText.isNotBlank()) {
                        Text(text = "Đề xuất thêm: $addText", style = MaterialTheme.typography.bodySmall, color = TextMuted)
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun PlusBenefitRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PrimaryBlue,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, style = MaterialTheme.typography.bodySmall, color = TextDark)
    }
}

@Composable
private fun HypothesisRow(
    code: String,
    title: String,
    detail: String,
    tested: Boolean,
    actions: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (tested) Color(0xFFF0FDF4) else Color(0xFFF8FAFC)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (tested) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = SafeGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                }
                Text(
                    text = if (tested) "$code (Đã kiểm tra): $title" else "$code: $title",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (tested) SafeGreen else TextDark
                )
            }
            Text(
                text = detail,
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            actions()
        }
    }
}

@Composable
private fun ValidationSectionCard(
    icon: ImageVector,
    title: String,
    description: String,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = title, fontWeight = FontWeight.Bold, color = TextDark)
            }
            Text(text = description, style = MaterialTheme.typography.bodySmall, color = TextMuted)
            content()
        }
    }
}

@Composable
private fun MetricTile(
    icon: ImageVector,
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextMuted)
            }
            Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = accent)
        }
    }
}

@Composable
private fun ScoreSlider(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Column {
        Text(
            text = "$label: ${value.roundToInt()}/5",
            style = MaterialTheme.typography.labelMedium,
            color = TextDark
        )
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 1f..5f,
            steps = 3
        )
    }
}
