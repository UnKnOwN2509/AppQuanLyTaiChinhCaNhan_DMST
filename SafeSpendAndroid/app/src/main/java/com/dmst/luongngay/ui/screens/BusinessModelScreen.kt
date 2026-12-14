package com.dmst.luongngay.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.dmst.luongngay.ui.theme.CautionAmber
import com.dmst.luongngay.ui.theme.PrimaryBlue
import com.dmst.luongngay.ui.theme.SafeGreen
import com.dmst.luongngay.ui.theme.TextDark
import com.dmst.luongngay.ui.theme.TextMuted

@Composable
fun BusinessModelScreen(
    uiState: AppUiState,
    onShareReport: () -> Unit
) {
    var selectedSubTab by remember { mutableIntStateOf(0) }
    val snap = uiState.snapshot
    val metrics = uiState.metrics

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E3A8A))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.BusinessCenter,
                            contentDescription = null,
                            tint = Color(0xFF93C5FD),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Mô hình Kinh doanh & Thị trường (CH2021)",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Text(
                        text = "Định vị Freemium cho sinh viên sống tự lập: Bản lõi 0đ trọn đời + gói nâng cao Lương Ngày Plus (15k/tháng hoặc 99k/năm).",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFDBEAFE)
                    )
                }
            }
        }

        // Sub-tab selector: BMC 9 o | VPC | Thi truong | UVP
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("BMC 9 ô", "VPC", "Thị trường", "UVP").forEachIndexed { idx, label ->
                    if (selectedSubTab == idx) {
                        Button(
                            onClick = { selectedSubTab = idx },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(label, style = MaterialTheme.typography.labelSmall)
                        }
                    } else {
                        OutlinedButton(
                            onClick = { selectedSubTab = idx },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(label, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        when (selectedSubTab) {
            0 -> {
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Group,
                        title = "1. Khách hàng (Customer-facing)",
                        blocks = listOf(
                            "Phân khúc khách hàng (Customer Segments)" to
                                "• Khách hàng chính: Sinh viên ĐH sống tự lập nhận trợ cấp đầu tháng, thanh toán QR thường xuyên (dùng miễn phí bản lõi & chuyển đổi gói Plus 15k/tháng hoặc 99k/năm).\n" +
                                "• Khách hàng thứ cấp: Phụ huynh chu cấp cho con học xa nhà (muốn biết con có đủ ăn cuối tháng nhưng không soi chi tiết) và sinh viên năm cuối / người mới đi làm.",
                            "Quan hệ khách hàng (Customer Relationships)" to
                                "• Tự phục vụ trong app (Onboarding 2 bước 1 chạm, không cần tạo tài khoản).\n" +
                                "• Nhắc nhở tích cực, không phán xét khi vượt ngưỡng.\n" +
                                "• Cộng đồng thử nghiệm sinh viên & tổng kết ẩn danh cuối tuần.",
                            "Kênh phân phối (Channels)" to
                                "• Google Play Store & file APK R8 (~2.3 MB) tải trực tiếp từ Landing Page.\n" +
                                "• CLB sinh viên, ký túc xá, nhóm tân sinh viên tại Hà Nội."
                        )
                    )
                }
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Diamond,
                        title = "2. Sản phẩm dịch vụ (Value Proposition)",
                        blocks = listOf(
                            "Giải pháp giá trị (Value Propositions)" to
                                "• Biết ngay hôm nay còn tiêu được bao nhiêu (${BudgetCalculator.formatVnd(snap.todayRemainingVnd)} ~ ${BudgetCalculator.formatMeals(snap.mealEquivalent)} suất cơm).\n" +
                                "• Thẻ nổi 3 nút mép trên khi mở app ngân hàng (không che camera QR).\n" +
                                "• Tự động đọc thông báo biến động số dư 100% cục bộ từ 6 ngân hàng/ví VN phổ biến, chặn OTP.\n" +
                                "• Tái cân bằng 00:00 không phán xét, hỗ trợ treo khoản [Trả hộ / Chia tiền] 24h."
                        )
                    )
                }
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Build,
                        title = "3. Hạ tầng kinh doanh (Infrastructure)",
                        blocks = listOf(
                            "Hoạt động chính (Key Activities)" to
                                "• Duy trì & cập nhật Regex nhận diện biến động số dư cho VCB, VietinBank, BIDV, Techcombank, MB, MoMo.\n" +
                                "• Tối ưu UX nhẹ nhàng, đo lường vòng lặp Build–Measure–Learn.",
                            "Nguồn lực chính (Key Resources)" to
                                "• Mã nguồn Android Offline-first (Kotlin/Compose) & bộ Regex đa ngân hàng.\n" +
                                "• Dữ liệu khảo sát hành vi chi tiêu sinh viên & đội ngũ phát triển.",
                            "Đối tác chính (Key Partners)" to
                                "• CLB sinh viên, Ban quản lý ký túc xá, chuyên gia cố vấn tài chính & UX.\n" +
                                "• Đối tác ưu đãi tài chính sinh viên minh bạch (thẻ sinh viên, học bổng, ví)."
                        )
                    )
                }
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.AccountBalanceWallet,
                        title = "4. Năng lực tài chính (Financial Viability)",
                        blocks = listOf(
                            "Cấu trúc chi phí (Cost Structure)" to
                                "• Chi phí máy chủ gần như 0đ ở giai đoạn đầu (100% xử lý cục bộ trên thiết bị).\n" +
                                "• Chi phí phát triển/bảo trì Regex ngân hàng, tài khoản Google Play & truyền thông tại trường ĐH.",
                            "Dòng doanh thu (Revenue Streams)" to
                                "• Freemium: Bản lõi 0đ trọn đời cho sinh viên; gói Lương Ngày Plus 15.000đ/tháng hoặc 99.000đ/năm (Hũ mục tiêu, tổng kết phụ huynh ẩn danh, báo cáo tháng).\n" +
                                "• Nguồn thu bổ trợ minh bạch từ đối tác ưu đãi tài chính/giáo dục dành cho sinh viên (không bán dữ liệu cá nhân)."
                        )
                    )
                }
            }

            1 -> {
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Person,
                        title = "Hồ sơ khách hàng — Tân sinh viên sống tự lập",
                        blocks = listOf(
                            "Việc cần làm (Customer Jobs)" to
                                "• Chi tiêu đủ từ đầu tháng tới cuối tháng, giữ hòa nhập khi đi ăn nhóm với bạn bè, không phải ghi chép thủ công.",
                            "Nỗi đau (Pains)" to
                                "• Ảo tưởng giàu đầu tháng khi nhận cục trợ cấp; quét QR không gây cảm giác xót tiền; ngại ghi chép tay; sợ app yêu cầu nhập tài khoản ngân hàng/lộ OTP; tâm lý tự trách bỏ app khi lỡ tiêu lố.",
                            "Lợi ích kỳ vọng (Gains)" to
                                "• Nhìn một con số hiểu ngay hôm nay tiêu được bao nhiêu, nhắc đúng lúc chuẩn bị quét QR, dữ liệu nằm hoàn toàn trên máy."
                        )
                    )
                }
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Diamond,
                        title = "Bản đồ giá trị — Lương Ngày MVP",
                        blocks = listOf(
                            "Sản phẩm & Dịch vụ" to
                                "• App Android (Adaptive Icon, R8 ~2.3 MB) + Home Screen Widget Pin tài chính + Thẻ nổi trước QR + gói Plus.",
                            "Thuốc giảm đau (Pain Relievers)" to
                                "• Tự đọc thông báo cục bộ từ 6 ngân hàng/ví VN (Zero-friction, chặn OTP); nút [Trả hộ / Chia tiền] treo 24h; nút [Chỉ xem số dư] cooldown 10 phút; san đều 00:00 không phán xét.",
                            "Yếu tố tạo lợi ích (Gain Creators)" to
                                "• Quy đổi ra suất cơm cuối tháng (30.000đ/suất); thanh Burn-rate; bản lõi 0đ trọn đời."
                        )
                    )
                }
            }

            2 -> {
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Group,
                        title = "Phân tách Khách hàng mục tiêu",
                        blocks = listOf(
                            "Khách hàng chính & Khách hàng thứ cấp" to
                                "• Khách hàng chính (người dùng & chuyển đổi trả phí): Sinh viên đại học sống xa nhà/tự lập tại các đô thị lớn, nhận trợ cấp theo tháng và thanh toán QR hằng ngày.\n" +
                                "• Khách hàng thứ cấp (không đóng vai trò chính trong doanh thu): Phụ huynh có con học đại học xa nhà; người mới đi làm năm đầu chưa quen quản lý dòng tiền."
                        )
                    )
                }
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.TrendingUp,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Phễu quy mô thị trường TAM – SAM – SOM",
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark
                                )
                            }

                            MarketFunnelRow(
                                tier = "TAM — Thị trường tổng thể",
                                value = "~264 tỷ đ/năm",
                                formula = "~2,2 triệu SV ĐH–CĐ tại VN thanh toán số × 120.000đ/người/năm",
                                progress = 1.0f,
                                barColor = PrimaryBlue
                            )
                            MarketFunnelRow(
                                tier = "SAM — Thị trường khả dụng",
                                value = "~78 tỷ đ/năm",
                                formula = "~650.000 SV xa nhà tại HN & TP.HCM dùng Android & QR × 120.000đ/năm",
                                progress = 0.30f,
                                barColor = SafeGreen
                            )
                            MarketFunnelRow(
                                tier = "SOM — Thị trường mục tiêu (1–2 năm đầu)",
                                value = "25.000 SV (~99 tr+/năm)",
                                formula = "25.000 SV tại HN dùng bản 0đ; chuyển đổi Plus 4% (~1.000 thuê bao × 99k/năm)",
                                progress = 0.10f,
                                barColor = CautionAmber
                            )
                        }
                    }
                }
            }

            else -> {
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.CompareArrows,
                        title = "Lợi thế cạnh tranh khác biệt (UVP)",
                        blocks = listOf(
                            "So sánh với các giải pháp hiện có" to
                                "• So với Money Lover / MISA Sổ Thu Chi: Các app truyền thống là công cụ HẬU KIỂM (ghi chép sau khi đã tiêu) và tính phí gói mở rộng ~59k–79k/tháng. Lương Ngày tập trung TIỀN KIỂM hành vi trước lúc quét QR và miễn phí 0đ tính năng lõi.\n" +
                                "• So với Safe to Spend 365: Phải nhập tay số dư; Lương Ngày tự động gom biến động 6 ngân hàng/ví Việt Nam cục bộ.\n" +
                                "• So với one sec: Chỉ tạo độ trễ hít thở chung chung; Lương Ngày hiển thị đúng số dư an toàn hôm nay & quy đổi suất cơm cuối tháng."
                        )
                    )
                }
                item {
                    CanvasSectionCard(
                        icon = Icons.Default.Assessment,
                        title = "Tín hiệu kiểm chứng hiện tại trên máy",
                        blocks = listOf(
                            "Số liệu đo được từ MVP" to
                                "• Khoảng dừng đã kích hoạt: ${metrics.pauseTriggeredCount} lần\n" +
                                "• Hành vi [Giữ lại tiền]: ${metrics.impulseAvoidedCount} lần\n" +
                                "• Cổng giả Lương Ngày Plus: ${metrics.fakeDoorClicksCount} lượt quan tâm (${metrics.fakeDoorSelectedPlan.ifBlank { "Chưa chọn" }})\n" +
                                "• Giả thuyết cốt lõi đã kiểm tra: ${metrics.hypothesesTestedCount}/3"
                        )
                    )
                }
            }
        }

        item {
            Button(
                onClick = onShareReport,
                colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Xuất số liệu MVP cho Báo cáo CH2021")
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun MarketFunnelRow(
    tier: String,
    value: String,
    formula: String,
    progress: Float,
    barColor: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = tier, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = TextDark)
            Text(text = value, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.ExtraBold, color = barColor)
        }
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = barColor,
            trackColor = Color(0xFFE2E8F0)
        )
        Text(text = formula, style = MaterialTheme.typography.labelSmall, color = TextMuted)
    }
}

@Composable
private fun CanvasSectionCard(
    icon: ImageVector,
    title: String,
    blocks: List<Pair<String, String>>
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
            blocks.forEach { (blockTitle, blockBody) ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = blockTitle,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodySmall,
                            color = PrimaryBlue
                        )
                        Text(
                            text = blockBody,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextDark
                        )
                    }
                }
            }
        }
    }
}
