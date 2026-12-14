# Lương Ngày (SafeSpend) — Trợ lý Quản lý Chi tiêu Trước Quét QR cho Sinh viên

> **Học phần:** CH2021 — Đổi mới Sáng tạo và Khởi nghiệp (Đại học Bách khoa Hà Nội)  
> **Nhóm thực hiện:** `[Điền tên nhóm]` • **Giảng viên hướng dẫn:** `[Điền họ tên GVHD]`  
> **Tải file cài đặt Android (R8 ~2.3 MB):** [`releases/LuongNgay-MVP.apk`](releases/LuongNgay-MVP.apk)  
> **Landing Page MVP (GitHub Pages dự kiến):** `https://unknown2509.github.io/AppQuanLyTaiChinhCaNhan_DMST/`  
> **Demo tương tác 4 tab trên trình duyệt:** [`prototype-preview.html`](prototype-preview.html)  
> **Link Google Form khảo sát khách hàng:** `[Điền link Google Form khảo sát của nhóm]`

> *Ghi chú sử dụng:* File `README.md` này được tổ chức khớp theo **8 mục của Mẫu Báo cáo Dự án Cuối kỳ (CH2021)** để làm khung nội dung chuẩn khi biên soạn bản Word (`15–20 trang`, phông Times New Roman cỡ `13`, không tính Phụ lục). Các ô `[Điền ...]` là dữ liệu thực tế của nhóm và kết quả khảo sát tối thiểu `20` khách hàng thật.

---

## 1. Mô tả thực trạng (Vấn đề)

### 1.1 Bốn câu hỏi trọng tâm về vấn đề
| Câu hỏi | Phân tích thực trạng |
| :--- | :--- |
| **Ai đang gặp vấn đề?** | Sinh viên đại học sống tự lập (đặc biệt là tân sinh viên năm nhất–năm hai sống xa nhà tại Hà Nội, TP.HCM), nhận trợ cấp gia đình hoặc thu nhập bán thời gian 1 lần vào đầu tháng (`3.000.000đ – 5.000.000đ/tháng`) và thanh toán hàng ngày bằng mã QR/ví điện tử. |
| **Vấn đề xảy ra khi nào? Ở đâu?** | Diễn ra liên tục theo chu kỳ tháng: **tuần đầu tháng** (vừa nhận trợ cấp, dễ chi tiêu quá tay ở quán cà phê, trà sữa, ăn vặt, mua sắm online) và **tuần cuối tháng** (cạn tiền sinh hoạt tại ký túc xá, phòng trọ, căng-tin). Điểm chạm phát sinh hành vi là **khoảnh khắc mở ứng dụng ngân hàng/ví chuẩn bị quét mã QR**. |
| **Mức độ nghiêm trọng như thế nào?** | Sinh viên thường rơi vào "ảo tưởng giàu đầu tháng" vì chưa tách ngay tiền trọ/điện nước cố định, cộng thêm thanh toán QR chỉ mất vài giây nên không tạo cảm giác xót tiền như rút tiền mặt. Các ứng dụng quản lý chi tiêu phổ biến yêu cầu nhập tay sau khi tiêu nên phần lớn sinh viên bỏ cuộc chỉ sau `3–7 ngày`. |
| **Gây ra hậu quả gì nếu không được giải quyết?** | Hụt tiền ăn uống dinh dưỡng vào tuần cuối tháng (chuyển sang ăn mì gói hoặc bỏ bữa), phải vay nóng bạn bè/ứng lương, căng thẳng tâm lý đầu tháng sau khi vừa nhận tiền đã phải trả nợ, và hình thành thói quen chi tiêu cảm tính kéo dài. |

### 1.2 Dữ liệu chứng minh nhu cầu thị trường *(cần điền số liệu thật khi viết báo cáo)*
- **Số liệu thứ cấp (báo cáo ngành/ngân hàng):** Bổ sung số liệu tăng trưởng thanh toán không tiền mặt / VietQR tại Việt Nam và tỷ trọng người trẻ Gen Z sử dụng ví điện tử/Mobile Banking hằng ngày *(trích nguồn Ngân hàng Nhà nước / NAPAS / Decision Lab / Visa tại Mục 7)*.
- **Số liệu sơ cấp từ khảo sát của nhóm (`>= 20` sinh viên):** `[Điền % sinh viên từng hụt tiền tuần cuối tháng]`, `[Điền % thanh toán QR mỗi ngày]`, `[Điền % từng bỏ app ghi chép thủ công vì lười nhập tay hoặc sợ lộ thông tin ngân hàng]`.

---

## 2. Nội dung ý tưởng

### a. Ý tưởng cốt lõi: Sản phẩm là gì?
**Lương Ngày (SafeSpend)** là ứng dụng Android xử lý **100% cục bộ (Offline-first)** giúp chuyển hóa khoản trợ cấp đầu tháng của sinh viên thành **"Pin tài chính theo ngày"**, kết hợp **khoảng dừng nhận thức** ngay tại thời điểm mở ứng dụng ngân hàng chuẩn bị quét QR và **tự động cân bằng không phán xét** vào `00:00` ngày hôm sau.

### b. Giải pháp mới ở đâu? Khác biệt gì? (UVP)
Thay vì làm một "cuốn sổ kế toán hậu kiểm" (chỉ thống kê sau khi tiền đã mất), **Lương Ngày** đặt trọng tâm vào **tiền kiểm hành vi trước khi quét QR** với 4 khác biệt cốt lõi:

| Tiêu chí | Lương Ngày (MVP) | App ghi chép truyền thống (Money Lover, MISA...) | Safe to Spend 365 / one sec |
| :--- | :--- | :--- | :--- |
| **Thời điểm tác động** | **Tiền kiểm ngay khi mở app bank trước lúc quét QR** | Hậu kiểm (sau khi đã chi tiền) | Chỉ hiển thị sau khi nhập hoặc chỉ tạo độ trễ thở |
| **Thu thập giao dịch** | **Tự động đọc thông báo cục bộ 6 ngân hàng/ví VN phổ biến** (`VCB, VietinBank iPay, BIDV, Techcombank, MB Bank, MoMo`), chặn OTP | Nhập tay hoặc thu phí gói đồng bộ | Nhập tay / không hỗ trợ thông báo ngân hàng VN |
| **Ngữ cảnh sinh viên** | Quy đổi ra **`suất cơm cuối tháng`** (`30.000đ/suất`), nút **`[Trả hộ / Chia tiền]`** treo 24h, **`[Chỉ xem số dư]`** 10 phút | Danh mục tài chính chung chung | Không có |
| **Tâm lý & Chi phí** | Cân bằng `00:00` nhẹ nhàng không phán xét; **bản lõi 0đ trọn đời** | Gói mở rộng `~59.000đ – 79.000đ/tháng` | Giới hạn tính năng / thu phí |

### c. Lợi ích mang lại cho khách hàng
- **Nhanh hơn & Ít ma sát hơn:** Không cần mở app ghi chép thủ công; nhìn 1 con số duy nhất ("Hôm nay còn `90.000đ` ~ `3.0 suất cơm`") trong `1 giây` trước lúc quét QR.
- **Rẻ hơn:** Bản lõi miễn phí `0đ` cho sinh viên; gói nâng cao *Lương Ngày Plus* chỉ `15.000đ/tháng` hoặc `99.000đ/năm`.
- **An toàn & Riêng tư hơn:** Dữ liệu tài chính lưu `100%` trên điện thoại (`SharedPreferences`), bộ lọc Regex chặn tuyệt đối mã OTP, quảng cáo và tin nhắn cá nhân; không yêu cầu đăng nhập tài khoản ngân hàng.
- **Bền vững hơn về tâm lý:** Không khóa ví hay báo đỏ trách móc khi lỡ chi vượt định mức; tự động san đều nhẹ phần vượt chi sang các ngày còn lại (luôn giữ sàn tối thiểu `>= 10.000đ/ngày`).

---

## 3. Phân tích thị trường

### 3.1 Phân khúc khách hàng mục tiêu
- **Nhóm khách hàng chính (người dùng lõi & chuyển đổi trả phí):** Sinh viên đại học/cao đẳng sống tự lập xa nhà tại các đô thị lớn, nhận trợ cấp theo tháng, dùng điện thoại Android và thanh toán QR hằng ngày. Sử dụng miễn phí bản lõi `0đ` và là đối tượng nâng cấp gói **Lương Ngày Plus** (`15.000đ/tháng` hoặc `99.000đ/năm`).
- **Nhóm khách hàng thứ cấp (không đóng vai trò chính trong doanh thu):**
  - *Phụ huynh có con học xa nhà:* Mong muốn biết tình trạng an toàn chi tiêu cuối tuần của con một cách ẩn danh mà không xâm phạm đời tư chi tiết.
  - *Sinh viên năm cuối / người mới đi làm năm đầu:* Chuyển tiếp từ trợ cấp gia đình sang quản lý lương tháng đầu tiên.

### 3.2 Chân dung khách hàng điển hình (Persona)
- **Họ tên mẫu:** Nguyễn Minh An — `19 tuổi`, sinh viên năm nhất sống tại ký túc xá/trọ tại Hà Nội.
- **Trợ cấp:** `4.500.000đ/tháng` (tiền trọ + điện nước `~1.850.000đ`, còn `~2.650.000đ` cho ăn uống & sinh hoạt).
- **Hành vi:** Thanh toán QR `3–5 lần/ngày`; hay trả hộ tiền ăn nhóm rồi đợi bạn chuyển lại; từng tải app ghi chép nhưng bỏ sau 5 ngày vì ngại nhập tay.
- **Mong muốn:** Biết giới hạn an toàn hôm nay ngay khi chuẩn bị quét mã QR, không bị làm phiền khi chỉ vào app kiểm tra số dư.

### 3.3 Ước tính quy mô thị trường (`TAM – SAM – SOM`)
*(Số liệu minh họa kèm giả định rõ ràng để nhóm đối chiếu & cập nhật nguồn trích dẫn chính thức khi viết bản Word):*

| Chỉ số | Định nghĩa & Công thức ước tính | Quy mô ước tính |
| :--- | :--- | :--- |
| **TAM** *(Total Addressable Market)* | Toàn bộ sinh viên ĐH–CĐ tại Việt Nam có sử dụng tài khoản ngân hàng / ví điện tử thanh toán số (`~2,2 triệu sinh viên` × giá trị dịch vụ tiềm năng `120.000đ/người/năm`). | **`~264 tỷ đồng / năm`** |
| **SAM** *(Serviceable Available Market)* | Sinh viên sống xa nhà tại các đô thị trọng điểm (Hà Nội, TP.HCM) sử dụng Android & thanh toán QR thường xuyên (`~650.000 sinh viên` × `120.000đ/người/năm`). | **`~78 tỷ đồng / năm`** |
| **SOM** *(Serviceable Obtainable Market)* | Mục tiêu 1–2 năm đầu tại các trường ĐH kỹ thuật/kinh tế Hà Nội: tiếp cận `25.000 sinh viên` dùng bản 0đ; tỷ lệ chuyển đổi gói Plus `4%` (`1.000 thuê bao` × `99.000đ/năm` ≈ `99 triệu đồng/năm` từ thuê bao + hợp tác ưu đãi sinh viên). | **`25.000 người dùng`** (`~99 triệu+/năm` từ gói Plus) |

---

## 4. Mô hình kinh doanh (Business Model Canvas — 9 cấu phần)

```mermaid
flowchart TB
    subgraph HA_TANG["HẠ TẦNG KINH DOANH"]
        KP["Đối tác chính (KP)<br/>• CLB sinh viên, BQL KTX<br/>• Cố vấn tài chính & UX<br/>• Đối tác ưu đãi SV minh bạch"]
        KA["Hoạt động chính (KA)<br/>• Bảo trì Regex đa ngân hàng VN<br/>• Tối ưu UX nhẹ, Build-Measure-Learn"]
        KR["Nguồn lực chính (KR)<br/>• Mã nguồn Android Offline-first<br/>• Bộ mẫu lọc giao dịch / chặn OTP"]
    end
    subgraph SAN_PHAM["SẢN PHẨM DỊCH VỤ"]
        VP["Giải pháp giá trị (VP)<br/>• Pin tài chính ngày + Suất cơm 30k<br/>• Khoảng dừng trước quét QR<br/>• Đọc thông báo 100% cục bộ<br/>• Cân bằng 00:00 không phán xét"]
    end
    subgraph KHACH_HANG["KHÁCH HÀNG"]
        CR["Quan hệ khách hàng (CR)<br/>• Tự phục vụ, không cần tài khoản<br/>• Nhắc tích cực không phán xét<br/>• Cộng đồng thử nghiệm sinh viên"]
        CH["Kênh phân phối (CH)<br/>• Google Play / APK trực tiếp<br/>• Landing Page (GitHub Pages)<br/>• CLB sinh viên, KTX ĐH"]
        CS["Phân khúc khách hàng (CS)<br/>• Chính: SV ĐH sống tự lập (0đ + Plus)<br/>• Thứ cấp: Phụ huynh, người mới đi làm"]
    end
    subgraph TAI_CHINH["NĂNG LỰC TÀI CHÍNH"]
        COST["Cấu trúc chi phí (C$)<br/>• Server ~0đ (xử lý cục bộ trên máy)<br/>• Bảo trì app, Google Play & truyền thông trường ĐH"]
        REV["Dòng doanh thu (R$)<br/>• Freemium: Bản lõi 0đ; Lương Ngày Plus (15k/tháng | 99k/năm)<br/>• Tài trợ / ưu đãi tài chính SV minh bạch (không bán dữ liệu)"]
    end
```

| Lĩnh vực | Cấu phần BMC | Nội dung cụ thể của Lương Ngày |
| :--- | :--- | :--- |
| **Khách hàng** | 1. Phân khúc khách hàng | **Chính:** Sinh viên ĐH sống tự lập dùng bản 0đ & nâng cấp gói Plus. **Thứ cấp:** Phụ huynh có con học xa nhà; người mới đi làm. |
| | 2. Quan hệ khách hàng | Tự phục vụ 1 chạm, không ép buộc tạo tài khoản; phản hồi tích cực không phán xét; cộng đồng trải nghiệm tại KTX/CLB. |
| | 3. Kênh phân phối | Google Play Store, file cài đặt `.apk`, Landing Page MVP (GitHub Pages), kênh CLB sinh viên & nhóm tân sinh viên. |
| **Sản phẩm dịch vụ** | 4. Giải pháp giá trị | Biết ngay giới hạn tiêu hôm nay trước khi quét QR; tự động hoàn toàn không cần ghi tay; bảo mật cục bộ không đọc OTP; san đều nhẹ nhàng lúc `00:00`. |
| **Hạ tầng kinh doanh** | 5. Hoạt động chính | Cập nhật bộ lọc Regex cho các ngân hàng/ví VN; đo lường tỷ lệ giữ tiền & chuyển đổi gói Plus; cải tiến liên tục từ phản hồi sinh viên. |
| | 6. Nguồn lực chính | Ứng dụng Android (Kotlin + Jetpack Compose) xử lý cục bộ, bộ test tự động 20 mẫu thông báo, đội ngũ phát triển & dữ liệu khảo sát. |
| | 7. Đối tác chính | CLB/Đoàn trường ĐH, chuyên gia tư vấn tài chính cá nhân, đối tác dịch vụ ưu đãi tài chính cho sinh viên. |
| **Năng lực tài chính** | 8. Cấu trúc chi phí | Chi phí vận hành server gần như `0đ` ở giai đoạn đầu (Offline-first); chi phí phát triển phần mềm, phí tài khoản Google Play & truyền thông campus. |
| | 9. Dòng doanh thu | **Freemium:** Bản Sinh viên `0đ` trọn đời; gói **Lương Ngày Plus** (`15.000đ/tháng` hoặc `99.000đ/năm`: hũ mục tiêu, tổng kết ẩn danh cho phụ huynh, báo cáo tháng); nguồn thu bổ trợ từ đối tác ưu đãi sinh viên minh bạch. |

---

## 5. Đội ngũ thực hiện

### 5.1 Thành viên nhóm & Phân công nhiệm vụ
| STT | MSSV | Họ và tên | Vai trò dự án | Điểm mạnh & Lý do phù hợp |
| :--- | :--- | :--- | :--- | :--- |
| 1 | `[Điền MSSV]` | `[Điền Họ tên]` | Trưởng nhóm & Phát triển Android MVP | `[Điền kỹ năng kỹ thuật / điều phối]` |
| 2 | `[Điền MSSV]` | `[Điền Họ tên]` | Nghiên cứu thị trường & Phỏng vấn KH | `[Điền kỹ năng khảo sát / phân tích]` |
| 3 | `[Điền MSSV]` | `[Điền Họ tên]` | Thiết kế UX/UI & Landing Page MVP | `[Điền kỹ năng thiết kế / trình bày]` |
| 4 | `[Điền MSSV]` | `[Điền Họ tên]` | Tài chính, BMC & Phân tích số liệu | `[Điền kỹ năng tài chính / báo cáo]` |
| 5 | `[Điền MSSV]` | `[Điền Họ tên]` | Kiểm thử MVP & Truyền thông demo | `[Điền kỹ năng kiểm thử / pitching]` |

### 5.2 Chuyên gia cần tham vấn thêm để triển khai thực tế
1. **Chuyên gia Tài chính cá nhân / Tâm lý học hành vi:** Hiệu chỉnh ngưỡng cảnh báo Pin (`50%`, `20%`), câu từ khoảng dừng không phán xét và mô hình tài chính gói Plus.
2. **Chuyên gia Bảo mật di động & Pháp lý dữ liệu (Nghị định 13/2023/NĐ-CP):** Kiểm định cơ chế `NotificationListenerService` xử lý cục bộ, đảm bảo tuân thủ chính sách Google Play về quyền đọc thông báo và dữ liệu cá nhân.
3. **Chuyên gia Growth / EdTech cho sinh viên:** Tối ưu kênh tiếp cận tại các trường đại học và mô hình hợp tác ưu đãi tài chính sinh viên minh bạch.

---

## 6. MVP (Sản phẩm khả dụng tối thiểu)

### 6.1 Chiến lược MVP & Ba giả thuyết cần kiểm chứng
Theo lý thuyết Tinh gọn (Lean Startup), dự án kết hợp **2 loại hình MVP**:
1. **MVP Đơn tính năng (Single-Feature MVP — App Android `SafeSpendAndroid/` + Demo Web `prototype-preview.html`):** Tập trung giải quyết đúng chuỗi cốt lõi *Lọc biến động cục bộ -> Pin tài chính -> Khoảng dừng trước QR -> Tái cân bằng 00:00* để đo hành vi `[Giữ lại tiền]`.
2. **MVP Cổng giả (Fake Door MVP — `index.html` & Tab `Kiểm chứng` trong App):** Đo mức độ quan tâm và sẵn sàng chi trả thực tế cho gói **Lương Ngày Plus** (`15.000đ/tháng` hoặc `99.000đ/năm`) trước khi đầu tư code tính năng nâng cao/backend.

**Ba giả thuyết cốt lõi kiểm tra trên tab `Kiểm chứng`:**
- **H1 (Không ma sát & Bảo mật):** Sinh viên sẵn sàng dùng hơn khi app tự nhận diện `10/10` biến động số dư đa ngân hàng cục bộ và chặn `10/10` OTP/tin rác.
- **H2 (Khoảng dừng nhận thức):** Nhắc số tiền an toàn + suất cơm ở mép trên lúc mở app ngân hàng giúp sinh viên giảm chi cảm tính mà không gây phiền phức.
- **H3 (Không phán xét):** Tự động san đều khoản vượt chi lúc `00:00` (giữ định mức ngày mới `>= 10.000đ`) giúp sinh viên tiếp tục dùng app thay vì bỏ cuộc.

### 6.2 Cấu trúc mã nguồn & Công cụ triển khai MVP
- [`index.html`](index.html) — **Landing Page MVP** (trình bày Vấn đề → Giải pháp UVP → Phễu Thị trường & BMC → Tải APK ~2.3 MB & Cổng giả Đăng ký dùng thử → Khảo sát Google Form & xuất Markdown).
- [`prototype-preview.html`](prototype-preview.html) — **Bản Demo tương tác 4 tab** trên trình duyệt (`Pin ngày`, `Cài đặt`, `Kiểm chứng`, `Mô hình KD`) kèm Android Home Widget mô phỏng.
- [`releases/LuongNgay-MVP.apk`](releases/LuongNgay-MVP.apk) — **Bản cài đặt Android Release (R8 minify & shrink, ~2.3 MB)** cài trực tiếp lên điện thoại Android 9.0+ khi thử nghiệm thực địa.
- [`SafeSpendAndroid/`](SafeSpendAndroid) — **Ứng dụng Android gốc** (`com.dmst.luongngay`, Kotlin + Jetpack Compose + Material 3, `minSdk = 28`, `targetSdk = 35`, Adaptive Launcher Icon):
  - `domain/NotificationParser.kt` — Bộ lọc chặn OTP/quảng cáo & trích xuất biến động số dư 6 ngân hàng/ví VN phổ biến (`Vietcombank`, `VietinBank iPay`, `BIDV SmartBanking`, `Techcombank`, `MB Bank`, `MoMo`).
  - `domain/BudgetCalculator.kt` — Tính định mức ngày, suất cơm `30.000đ`, Burn-rate, cân bằng `00:00` và quyết định vòng lặp *Build–Measure–Learn* (`Persevere / Iterate / Pivot`).
  - `data/BudgetRepository.kt` — Lưu trữ cục bộ `100%` (`SharedPreferences`), quản lý `Trả hộ 24h`, Cooldown `10 phút`, số liệu MVP & xuất báo cáo kiểm chứng.
  - `service/BankNotificationListenerService.kt`, `service/BankAppMonitorService.kt`, `notification/FloatingPauseBanner.kt`, `notification/CognitivePauseNotifier.kt` — Lắng nghe biến động & bật **Thẻ nổi mép trên (`SYSTEM_ALERT_WINDOW`)** + Heads-up Notification kèm đủ 3 nút `[Giữ lại tiền]`, `[Trả hộ / Chia tiền]`, `[Chỉ xem số dư]`.
  - `widget/FinancialBatteryWidgetProvider.kt` & `worker/MidnightRecalibrationWorker.kt` — Widget màn hình chính & lịch cân bằng `00:05`.
  - `ui/screens/` — `OnboardingScreen.kt` (2 bước trực quan), `HomeDashboardScreen.kt` (`Pin ngày`), `SettingsScreen.kt` (`Cài đặt & 5 quyền`), `MvpValidationScreen.kt` (`Kiểm chứng`), `BusinessModelScreen.kt` (`Mô hình KD`).
  - `app/src/test/java/com/dmst/luongngay/BudgetAndParserTest.kt` — Bộ **8 Unit Tests** kiểm chứng logic tính toán, lọc Regex và vòng lặp MVP.

### 6.3 Hướng dẫn bật GitHub Pages & Build file `.APK`
1. **Bật Landing Page trên GitHub Pages:**
   - Vào **Settings → Pages** trên repo GitHub `AppQuanLyTaiChinhCaNhan_DMST`.
   - Mục **Source** chọn `Deploy from a branch`, chọn nhánh `main` / thư mục `/ (root)` → **Save**.
   - Truy cập `https://unknown2509.github.io/AppQuanLyTaiChinhCaNhan_DMST/` (và `/prototype-preview.html` cho bản Demo 4 tab).
2. **Build `.APK` R8 gọn nhẹ (~2.3 MB) bằng Android Studio / Gradle:**
   - Mở thư mục `SafeSpendAndroid/` bằng Android Studio (JDK 17/21, Android SDK 35).
   - Chạy kiểm thử & build bản Release R8 từ terminal: `.\gradlew.bat testDebugUnitTest assembleRelease`
   - File cài đặt xuất ra tại: `SafeSpendAndroid/app/build/outputs/apk/release/app-release.apk` (đã đóng gói sẵn tại [`releases/LuongNgay-MVP.apk`](releases/LuongNgay-MVP.apk)).

### 6.4 Kịch bản Demo MVP khi thuyết trình (`3–5 phút`)
1. Mở Landing Page [`index.html`](index.html) giới thiệu giá trị cốt lõi & chuyển sang bản Demo [`prototype-preview.html`](prototype-preview.html) (hoặc App Android thật).
2. **Nhận trợ cấp `+4.5tr`:** Tách tiền trọ/điện nước cố định → ra định mức an toàn mỗi ngày (`Pin ngày`).
3. **Mở MB Bank chuẩn bị quét QR:** Heads-up Notification bật ở mép trên không che mã QR, thử `[Giữ lại tiền]` / `[Trả hộ 24h]` / `[Chỉ xem số dư]`.
4. **Chi vượt `150%` & qua `00:00`:** Chứng minh cơ chế san đều nhẹ không phán xét (`>= 10.000đ/ngày`).
5. Mở tab **Kiểm chứng** & **Mô hình KD**: Trình bày 3 giả thuyết `H1–H3`, Cổng giả *Lương Ngày Plus* và chỉ số vòng lặp *Xây dựng – Đo lường – Học hỏi*.

---

## 7. Tài liệu tham khảo

### Sách & Giáo trình
1. Eric Ries (2012). *Khởi nghiệp tinh gọn (The Lean Startup)*. Nhà xuất bản Thời đại.
2. Nguyễn Đặng Tuấn Minh (2007). *Khởi nghiệp đổi mới sáng tạo - Tư duy và công cụ*. Nhà xuất bản Phụ nữ.
3. Nhóm chuyên môn ĐMST&KN (2025). *Bài giảng Học phần Đổi mới sáng tạo và khởi nghiệp (CH2021)*. Đại học Bách khoa Hà Nội.

### Website, Báo cáo thị trường & Nguồn tham khảo *(nhóm cập nhật URL và ngày truy cập thực tế)*
4. `[Điền Tên tác giả / Tổ chức (Ngày xuất bản)].` *`[Tên báo cáo về thanh toán QR / không tiền mặt tại Việt Nam]`*. `[Tên website]`. `[URL]`.
5. `[Điền Tên tác giả / Tổ chức (Ngày xuất bản)].` *`[Tên báo cáo về hành vi chi tiêu Gen Z / sinh viên Việt Nam]`*. `[Tên website]`. `[URL]`.

---

## 8. Phụ lục

### 8.1 Bộ câu hỏi phỏng vấn khách hàng (`>= 20` sinh viên)
1. *Thông tin nền:* Bạn đang là sinh viên năm mấy, sống ở KTX hay thuê trọ, và nhận trợ cấp/thu nhập trung bình bao nhiêu mỗi tháng?
2. *Thói quen thanh toán:* Mỗi ngày bạn thanh toán bằng quét mã QR (Ngân hàng/MoMo/ZaloPay) khoảng bao nhiêu lần?
3. *Vấn đề thực tế:* Trong 3 tháng gần đây, bạn có từng bị thiếu tiền sinh hoạt vào tuần cuối tháng không? Nguyên nhân chính là gì?
4. *Cách xử lý hiện tại:* Bạn đã từng dùng app quản lý chi tiêu hoặc ghi chú trên điện thoại chưa? Nếu đã bỏ, lý do bạn dừng là gì?
5. *Rào cản bảo mật:* Bạn cảm thấy thế nào nếu một ứng dụng yêu cầu liên kết tài khoản ngân hàng so với việc chỉ đọc thông báo biến động số dư cục bộ trên máy (chặn OTP)?
6. *Phản ứng với MVP:* Khi chuẩn bị quét mã QR, nếu màn hình hiện nhắc nhẹ số tiền an toàn còn lại hôm nay (quy đổi ra suất cơm) kèm nút `[Giữ lại tiền]` và `[Trả hộ 24h]`, điều đó có giúp bạn cân nhắc lại không?
7. *Định giá & Cổng giả Plus:* Với bản miễn phí `0đ` cho các tính năng lõi, bạn có sẵn sàng trả `15.000đ/tháng` (hoặc `99.000đ/năm`) cho gói nâng cao (hũ tiết kiệm mục tiêu, gửi tổng kết ẩn danh cho phụ huynh, báo cáo tháng) không? Vì sao?
8. *Góp ý cải tiến:* Điều gì ở mẫu thử Lương Ngày khiến bạn thích nhất, và bạn muốn sửa/thêm tính năng nào để dùng hằng ngày?

### 8.2 Bảng tổng hợp kết quả phỏng vấn khách hàng *(Mẫu chờ điền dữ liệu thật từ Google Form / phỏng vấn trực tiếp)*

> *Lưu ý:* Tuyệt đối giữ nguyên dữ liệu thực tế từ người được phỏng vấn. Nhóm điền đầy đủ từ `#01` đến `#20` (hoặc nhiều hơn) kèm link Google Form và biểu đồ tổng hợp vào báo cáo Word.

| STT | Đối tượng (Tên/Năm học) | Có từng hụt tiền cuối tháng? | Đã từng dùng & bỏ app ghi chép? | Đánh giá Khoảng dừng trước QR (1–5) | Quan tâm bản 0đ / gói Plus? | Góp ý chính |
| :---: | :--- | :---: | :---: | :---: | :---: | :--- |
| 01 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 02 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 03 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 04 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 05 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 06 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 07 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 08 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 09 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 10 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 11 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 12 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 13 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 14 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 15 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 16 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 17 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 18 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 19 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |
| 20 | `[Điền]` | `[Có/Không]` | `[Có/Không]` | `[1-5]` | `[0đ / Plus]` | `[Điền]` |

### 8.3 Checklist minh chứng đính kèm Phụ lục báo cáo Word
- [ ] Ảnh chụp giao diện MVP (4 tab Android / Demo Web & Heads-up Notification trước QR)
- [ ] Link Landing Page đã bật GitHub Pages (`index.html`) và Link Google Form khảo sát
- [ ] Bảng câu hỏi và câu trả lời gốc của tối thiểu `20` khách hàng thật
- [ ] Biểu đồ tổng hợp kết quả khảo sát & dữ liệu phản hồi cải tiến sản phẩm
