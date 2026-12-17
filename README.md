# SafeSpend — Trợ lý Quản lý Chi tiêu Không Tiền Mặt cho Sinh viên

> **Đổi mới Sáng tạo và Khởi nghiệp (Đại học Bách khoa Hà Nội)**  
> **Nhóm thực hiện:** Nhóm 5 Tỷ Phú Tương Lai  
> **Tải file cài đặt Android (Signed R8 • ~2.34 MB):** [`releases/SafeSpend.apk`](releases/SafeSpend.apk)  
> **Landing Page sản phẩm (GitHub Pages dự kiến):** `https://unknown2509.github.io/AppQuanLyTaiChinhCaNhan_DMST/`  
> **Demo tương tác 4 tab trên trình duyệt:** [`prototype-preview.html`](prototype-preview.html)  
> **Link Google Form khảo sát khách hàng:** https://forms.gle/4bzTLJbpKd2ddiGg8

> *Ghi chú sử dụng:* File `README.md` này được tổ chức khớp theo **8 mục của Mẫu Báo cáo Dự án Cuối kỳ (CH2021)** để làm khung nội dung chuẩn khi biên soạn bản Word (`15–20 trang`, phông Times New Roman cỡ `13`, không tính Phụ lục). Các ô `[Điền ...]` là dữ liệu thực tế của nhóm và kết quả khảo sát tối thiểu `20` khách hàng thật.

---

## 1. Mô tả thực trạng (Vấn đề)

### 1.1 Bốn câu hỏi trọng tâm về vấn đề
| Câu hỏi | Phân tích thực trạng |
| :--- | :--- |
| **Ai đang gặp vấn đề?** | Sinh viên đại học sống tự lập (đặc biệt là tân sinh viên năm nhất–năm hai sống xa nhà tại Hà Nội, TP.HCM), nhận trợ cấp gia đình hoặc thu nhập bán thời gian 1 lần vào đầu tháng (`3.000.000đ – 5.000.000đ/tháng`) và thanh toán không tiền mặt hàng ngày (chuyển khoản, quét mã VietQR, ví điện tử). |
| **Vấn đề xảy ra khi nào? Ở đâu?** | Diễn ra liên tục theo chu kỳ tháng: **tuần đầu tháng** (vừa nhận trợ cấp, dễ chi tiêu quá tay ở quán cà phê, trà sữa, ăn vặt, mua sắm online) và **tuần cuối tháng** (cạn tiền sinh hoạt tại ký túc xá, phòng trọ, căng-tin). Điểm chạm phát sinh hành vi là **khoảnh khắc mở ứng dụng ngân hàng/ví chuẩn bị thanh toán không tiền mặt (chuyển khoản hoặc quét mã QR)**. |
| **Mức độ nghiêm trọng như thế nào?** | Sinh viên thường rơi vào "ảo tưởng giàu đầu tháng" vì chưa tách ngay tiền trọ/điện nước cố định, cộng thêm thao tác chuyển khoản và quét QR chỉ mất vài giây nên không tạo cảm giác xót tiền như rút tiền mặt. Các ứng dụng quản lý chi tiêu phổ biến yêu cầu nhập tay sau khi tiêu nên phần lớn sinh viên bỏ cuộc chỉ sau `3–7 ngày`. |
| **Gây ra hậu quả gì nếu không được giải quyết?** | Hụt tiền ăn uống dinh dưỡng vào tuần cuối tháng (chuyển sang ăn mì gói hoặc bỏ bữa), phải vay nóng bạn bè/ứng lương, căng thẳng tâm lý đầu tháng sau khi vừa nhận tiền đã phải trả nợ, và hình thành thói quen chi tiêu cảm tính kéo dài. |

### 1.2 Dữ liệu chứng minh nhu cầu thị trường
- **Số liệu thứ cấp (báo cáo ngành/ngân hàng):** Bổ sung số liệu tăng trưởng thanh toán không tiền mặt / chuyển khoản VietQR tại Việt Nam và tỷ trọng người trẻ Gen Z sử dụng ví điện tử/Mobile Banking hằng ngày *(trích nguồn Ngân hàng Nhà nước / NAPAS / Decision Lab / Visa tại Mục 7)*.
- **Số liệu sơ cấp từ khảo sát thực tế của nhóm (`n = 21` sinh viên, chủ yếu tại Hà Nội — `85,7%`):**
  - **`95,2%` (`20/21`)** sử dụng **thanh toán không tiền mặt** hằng ngày (`90,5%` chuyển khoản / quét mã VietQR ngân hàng, `52,4%` dùng thêm hoặc dùng ví điện tử).
  - **`76,2%` (`16/21`)** từng rơi vào cảnh đầu tháng chi thoải mái, tuần cuối tháng hụt tiền (`19,0%` gặp hầu như tháng nào cũng bị, `14,3%` gặp `4–7 tháng/năm`, `42,9%` gặp `1–3 tháng/năm`).
  - **`61,9%` (`13/21`)** hiện **không ghi chép gì** (chỉ mở app ngân hàng xem số dư); nhóm có ghi chép thì ngại nhập tay rườm rà khi chuyển khoản/quét QR nhiều khoản nhỏ lẻ.
  - **`57,1%` (`12/21`)** sẵn sàng cấp quyền đọc thông báo biến động số dư **nếu app xử lý cục bộ hoàn toàn (không OTP/mật khẩu) và có kiểm chứng uy tín**, thêm `14,3%` (`3/21`) sẵn sàng dùng bản nhập số dư thủ công.
  - **`28,6%` (`6/21`)** bày tỏ sẵn sàng trả phí nếu app giúp tiết kiệm `300.000–500.000đ/tháng`: **`9,5%` (`2/21`)** chọn gói tháng (`15.000–25.000đ/tháng`) và **`19,0%` (`4/21`)** chọn gói mở khóa trọn đời (`59.000–99.000đ`).

---

## 2. Nội dung ý tưởng

### a. Ý tưởng cốt lõi: Sản phẩm là gì?
**SafeSpend** là ứng dụng Android xử lý **100% cục bộ (Offline-first, không quảng cáo, không gửi dữ liệu lên máy chủ)** giúp chuyển hóa khoản ngân sách đầu tháng của sinh viên thành **"Pin tài chính theo ngày"**, kết hợp **thẻ nổi nhắc nhẹ trước khi thanh toán không tiền mặt (chuyển khoản / quét QR)**, **thông báo số dư an toàn ngay sau mỗi giao dịch** và **tự động cân bằng không phán xét** vào `00:00` ngày hôm sau.

### b. Giải pháp mới ở đâu? Khác biệt gì? (UVP)
Thay vì làm một "cuốn sổ kế toán hậu kiểm" (chỉ thống kê sau khi tiền đã mất), **SafeSpend** đặt trọng tâm vào **tiền kiểm hành vi trước khi thanh toán không tiền mặt & phản hồi số dư an toàn tức thì** với 4 khác biệt cốt lõi:

| Tiêu chí | SafeSpend (MVP) | App ghi chép truyền thống (Money Lover, MISA...) | Safe to Spend 365 / one sec |
| :--- | :--- | :--- | :--- |
| **Thời điểm tác động** | **Tiền kiểm ngay khi mở app bank trước lúc chuyển khoản/quét QR & Báo số dư an toàn ngay sau giao dịch** | Hậu kiểm (sau khi đã chi tiền) | Chỉ hiển thị sau khi nhập hoặc chỉ tạo độ trễ thở |
| **Thu thập giao dịch** | **Tự động đọc thông báo cục bộ 6 ngân hàng/ví VN phổ biến** (`VCB, VietinBank iPay, BIDV, Techcombank, MB Bank, MoMo`), chặn OTP | Nhập tay hoặc thu phí gói đồng bộ | Nhập tay / không hỗ trợ thông báo ngân hàng VN |
| **Quảng cáo & Riêng tư** | **0 quảng cáo • 100% dữ liệu nằm trên máy, không máy chủ** | Có quảng cáo / Đồng bộ cloud | Giới hạn tính năng miễn phí |
| **Chi phí cho sinh viên** | **Free `0đ` • Plus `15.000đ/tháng` • Pro `99.000đ` trọn đời** | Gói mở rộng `~59.000đ – 79.000đ/tháng` | Thu phí định kỳ |

### c. Lợi ích mang lại cho khách hàng
- **Nhanh hơn & Dễ tương tác hơn:** Không tạo sẵn lịch sử giả; ngay màn **Tổng quan** đặt sẵn 2 nút cốt lõi `[Ngân sách & Chu kỳ]` và `[Đã chi trước đó]` giúp nhập số tiền có dấu chấm phân cách (`1.500.000đ`), gộp gọn `1` khoản chi cố định, chọn ngày nạp ngân sách (Refill), tự động cộng thu nhập thêm trong tháng và nhìn rõ 1 con số an toàn trong `1 giây`.
- **Bảo vệ mục tiêu tiết kiệm & quản lý dư nợ minh bạch:** Đề xuất trích `10%` trên tổng ngân sách tháng (kể cả tiền dư chuyển từ tháng trước & thu nhập thêm); đến ngày Refill tự cộng tiền dư sang tháng sau hoặc hỏi có trừ khoản dư nợ hay không; hiển thị Burn-rate vượt `100%` kèm cảnh báo *"Bạn đang dư nợ Xđ"*.
- **Động lực gamification & Chi phí hợp lý cho sinh viên:** Gói **Free (`0đ`)** đủ toàn bộ tính năng lõi và giữ **Streak an toàn 30 ngày** được tự động mở **SafeSpend Plus miễn phí 7 ngày** (ẩn Streak trong thời gian dùng thử để tránh nhầm lẫn); gói **Plus (`15.000đ/tháng`)** mở Burn-rate theo ngày Refill, tự động trích `10%` tiết kiệm & Home Widget; gói **Pro (`99.000đ` trọn đời)** mở khóa vĩnh viễn toàn bộ Plus + Hũ mục tiêu cảnh báo hụt quỹ + Xuất báo cáo CSV.
- **An toàn & Riêng tư tuyệt đối:** Dữ liệu lưu `100%` cục bộ (`SharedPreferences`), bộ lọc Regex chặn tuyệt đối mã OTP và tin nhắn cá nhân; không yêu cầu đăng nhập tài khoản ngân hàng, không quảng cáo in-app.
- **Bền vững về tâm lý:** Không khóa ví hay báo đỏ trách móc khi lỡ chi vượt định mức; tự động san đều nhẹ phần vượt chi sang các ngày còn lại (luôn giữ sàn tối thiểu `>= 10.000đ/ngày`).

---

## 3. Phân tích thị trường

### 3.1 Phân khúc khách hàng mục tiêu
- **Nhóm khách hàng chính (người dùng lõi & chuyển đổi trả phí):** Sinh viên đại học/cao đẳng sống tự lập xa nhà tại các đô thị lớn, nhận trợ cấp theo tháng, dùng điện thoại Android và **thanh toán không tiền mặt** hằng ngày. Sử dụng miễn phí gói **Free `0đ`** và nâng cấp lên **SafeSpend Plus (`15.000đ/tháng`)** hoặc **SafeSpend Pro (`99.000đ` trọn đời)**.
- **Nhóm khách hàng thứ cấp (không đóng vai trò chính trong doanh thu):**
  - *Phụ huynh có con học xa nhà:* Quan tâm việc con duy trì thói quen chi tiêu an toàn tới cuối tháng.
  - *Sinh viên năm cuối / người mới đi làm năm đầu:* Chuyển tiếp từ trợ cấp gia đình sang quản lý lương tháng đầu tiên.

### 3.2 Chân dung khách hàng điển hình (Persona)
- **Họ tên mẫu:** Nguyễn Minh An — `19 tuổi`, sinh viên năm nhất sống tại ký túc xá/trọ tại Hà Nội.
- **Trợ cấp:** `4.500.000đ/tháng` (tiền trọ + điện nước `~2.000.000đ`, còn `~2.500.000đ` cho ăn uống & sinh hoạt).
- **Hành vi:** Thanh toán không tiền mặt (chuyển khoản / quét mã QR / ví điện tử) `3–5 lần/ngày`; hay tải app giữa tháng khi đã tiêu một phần trợ cấp; từng tải app ghi chép nhưng bỏ sau 5 ngày vì ngại nhập tay và phiền vì quảng cáo.
- **Mong muốn:** Biết giới hạn an toàn hôm nay ngay khi chuẩn bị chuyển khoản/quét QR, nhận báo số dư an toàn sau giao dịch và không bị làm phiền khi chỉ vào app kiểm tra số dư.

### 3.3 Ước tính quy mô thị trường (`TAM – SAM – SOM`) theo dữ liệu khảo sát (`n = 21`)
Từ khảo sát `21` sinh viên (chủ yếu tại Hà Nội), tỷ lệ sử dụng thanh toán không tiền mặt đạt **`95,2%` (`20/21`)** và tỷ lệ sẵn sàng chi trả theo bảng giá hiện tại (**Plus `15.000đ/tháng` = `180.000đ/năm`** và **Pro `99.000đ` trọn đời**) là:
- **Gói Plus (`15.000đ/tháng`):** `2/21` (`9,5%`)
- **Gói Pro (`99.000đ` trọn đời):** `4/21` (`19,0%`)
- **ARPU kỳ vọng theo khảo sát (năm đầu):** `(2/21 × 180.000đ) + (4/21 × 99.000đ) = 36.000đ / sinh viên / năm`.

| Chỉ số | Định nghĩa & Công thức ước tính | Quy mô ước tính |
| :--- | :--- | :--- |
| **TAM** *(Total Addressable Market)* | Toàn bộ sinh viên ĐH–CĐ tại Việt Nam có sử dụng thanh toán không tiền mặt (`~2,2 triệu SV × 95,2% ≈ 2,1 triệu SV`) × ARPU theo tỷ lệ khảo sát `36.000đ/SV/năm`. | **`~75,6 tỷ đồng / năm`** |
| **SAM** *(Serviceable Available Market)* | Sinh viên tại Hà Nội dùng Android & thanh toán không tiền mặt (`~400.000 SV` trên địa bàn Hà Nội) × ARPU theo tỷ lệ khảo sát `36.000đ/SV/năm`. | **`~14,4 tỷ đồng / năm`** |
| **SOM** *(Serviceable Obtainable Market)* | Mục tiêu năm 1–2 tại các trường ĐH Hà Nội: tiếp cận `25.000 sinh viên`; áp hệ số chiết khấu thận trọng bằng `1/4` ý định khảo sát (`~7,1%` chuyển đổi thực: `~2,4%` Plus `≈ 595 SV × 180k` + `~4,8%` Pro `≈ 1.190 SV × 99k`, ARPU thực `≈ 9.000đ/SV/năm`). *(Trần tiềm năng nếu đạt đúng `28,6%` khảo sát là `~900 triệu đồng/năm`.)* | **`25.000 người dùng`** (`~225 triệu đ/năm`) |

---

## 4. Mô hình kinh doanh (Business Model Canvas — 9 cấu phần)

```mermaid
flowchart TB
    subgraph HA_TANG["HẠ TẦNG KINH DOANH"]
        KP["Đối tác chính (KP)<br/>• CLB sinh viên, BQL KTX<br/>• Cố vấn tài chính & UX<br/>• Google Play Console"]
        KA["Hoạt động chính (KA)<br/>• Bảo trì Regex 6 ngân hàng/ví VN<br/>• Tối ưu UX nhẹ & phát hành qua Play Store"]
        KR["Nguồn lực chính (KR)<br/>• Mã nguồn Android Offline-first<br/>• Bộ test tự động & Release Keystore"]
    end
    subgraph SAN_PHAM["SẢN PHẨM DỊCH VỤ"]
        VP["Giải pháp giá trị (VP)<br/>• Pin ngày & Ngày nạp ngân sách (Refill)<br/>• Tiết kiệm 10%, Tiền dư & Cảnh báo dư nợ<br/>• Streak 30 ngày mở Plus miễn phí 7 ngày<br/>• 100% cục bộ, không quảng cáo"]
    end
    subgraph KHACH_HANG["KHÁCH HÀNG"]
        CR["Quan hệ khách hàng (CR)<br/>• Tự phục vụ, không cần tài khoản<br/>• Nhắc tích cực không phán xét<br/>• Cộng đồng thử nghiệm sinh viên"]
        CH["Kênh phân phối (CH)<br/>• Google Play (Internal Testing -> Production)<br/>• Landing Page & APK đã ký<br/>• CLB sinh viên, KTX ĐH"]
        CS["Phân khúc khách hàng (CS)<br/>• Chính: SV ĐH sống tự lập (Free/Plus/Pro)<br/>• Thứ cấp: Phụ huynh, người mới đi làm"]
    end
    subgraph TAI_CHINH["NĂNG LỰC TÀI CHÍNH"]
        COST["Cấu trúc chi phí (C$)<br/>• Server ~0đ (100% xử lý cục bộ trên máy)<br/>• Phí tài khoản Google Play, bảo trì app & truyền thông ĐH"]
        REV["Dòng doanh thu (R$)<br/>• Thuần Freemium (Không quảng cáo):<br/>  - Free: 0đ trọn đời<br/>  - Plus: 15.000đ/tháng<br/>  - Pro: 99.000đ trọn đời"]
    end
```

| Lĩnh vực | Cấu phần BMC | Nội dung cụ thể của SafeSpend |
| :--- | :--- | :--- |
| **Khách hàng** | 1. Phân khúc khách hàng | **Chính:** Sinh viên ĐH sống tự lập dùng bản Free & nâng cấp Plus/Pro. **Thứ cấp:** Phụ huynh có con học xa nhà; người mới đi làm. |
| | 2. Quan hệ khách hàng | Tự phục vụ 1 chạm, không ép buộc tạo tài khoản; phản hồi tích cực không phán xét; cộng đồng trải nghiệm tại KTX/CLB. |
| | 3. Kênh phân phối | Google Play Store (Internal Testing → Production), Landing Page GitHub Pages, file cài đặt `SafeSpend.apk`, kênh CLB sinh viên. |
| **Sản phẩm dịch vụ** | 4. Giải pháp giá trị | Biết ngay giới hạn tiêu hôm nay trước khi thanh toán không tiền mặt; tự động báo số dư an toàn sau giao dịch; bảo mật cục bộ 100% không quảng cáo; san đều lúc `00:00`. |
| **Hạ tầng kinh doanh** | 5. Hoạt động chính | Cập nhật bộ lọc Regex cho 6 ngân hàng/ví VN; tối ưu độ ổn định thông báo trên nhiều dòng máy Android; cải tiến UI/UX theo phản hồi người dùng. |
| | 6. Nguồn lực chính | Ứng dụng Android (Kotlin + Jetpack Compose) xử lý cục bộ, bộ 15 Unit Tests tự động, đội ngũ phát triển & dữ liệu khảo sát thực tế. |
| | 7. Đối tác chính | CLB/Đoàn trường ĐH, chuyên gia tư vấn tài chính cá nhân, chuyên gia bảo mật di động & UX. |
| **Năng lực tài chính** | 8. Cấu trúc chi phí | Chi phí vận hành server gần như `0đ` (100% xử lý cục bộ trên thiết bị); chi phí phát triển phần mềm, phí đăng ký Google Play & truyền thông campus. |
| | 9. Dòng doanh thu | **Thuần Freemium (Không quảng cáo in-app):** **Free** `0đ` trọn đời (giữ Streak 30 ngày mở Plus miễn phí 7 ngày); **Plus** `15.000đ/tháng` (Burn-rate theo ngày Refill & dư nợ >100%, tự động trích `10%` tiết kiệm, Home Widget); **Pro** `99.000đ` trọn đời (mở khóa toàn bộ Plus vĩnh viễn + Hũ tiết kiệm mục tiêu cảnh báo hụt quỹ + Xuất báo cáo CSV). |

---

## 5. Đội ngũ thực hiện

### 5.1 Thành viên nhóm & Phân công nhiệm vụ
| STT | MSSV | Họ và tên | Vai trò dự án | Điểm mạnh & Lý do phù hợp |
| :--- | :--- | :--- | :--- | :--- |
| 1 | `[Điền MSSV]` | `[Điền Họ tên]` | Trưởng nhóm & Phát triển Android MVP | `[Điền kỹ năng kỹ thuật / điều phối]` |
| 2 | `[Điền MSSV]` | `[Điền Họ tên]` | Nghiên cứu thị trường & Phỏng vấn KH | `[Điền kỹ năng khảo sát / phân tích]` |
| 3 | `[Điền MSSV]` | `[Điền Họ tên]` | Thiết kế UX/UI & Landing Page | `[Điền kỹ năng thiết kế / trình bày]` |
| 4 | `[Điền MSSV]` | `[Điền Họ tên]` | Tài chính, BMC & Phân tích số liệu | `[Điền kỹ năng tài chính / báo cáo]` |
| 5 | `[Điền MSSV]` | `[Điền Họ tên]` | Kiểm thử thực địa & Truyền thông demo | `[Điền kỹ năng kiểm thử / pitching]` |

### 5.2 Chuyên gia cần tham vấn thêm để triển khai thực tế
1. **Chuyên gia Tài chính cá nhân / Tâm lý học hành vi:** Hiệu chỉnh ngưỡng cảnh báo Pin (`50%`, `20%`), câu từ khoảng dừng không phán xét và cấu trúc gói Plus/Pro.
2. **Chuyên gia Bảo mật di động & Pháp lý dữ liệu (Nghị định 13/2023/NĐ-CP):** Kiểm định cơ chế `NotificationListenerService` xử lý cục bộ, hoàn thiện hồ sơ xét duyệt quyền nhạy cảm trên Google Play Console.
3. **Chuyên gia Growth / EdTech cho sinh viên:** Tối ưu kênh tiếp cận tại các trường đại học.

---

## 6. MVP (Sản phẩm khả dụng tối thiểu)

### 6.1 Thiết kế MVP & Phân tầng tính năng thực tế
App Android **SafeSpend** và bản mô phỏng [`prototype-preview.html`](prototype-preview.html) được thiết kế như một sản phẩm người dùng thực thụ (bỏ các tab kỹ thuật/nội bộ, khởi tạo **lịch sử giao dịch hoàn toàn trống** và có nút **Reset lại từ đầu** trong `Cài đặt` để giảng viên kiểm thử mới tinh):

| Gói | Mức giá | Tính năng |
| :--- | :--- | :--- |
| **SafeSpend Free** | `0đ` trọn đời | Pin tài chính ngày, gộp 1 khoản chi cố định, ngày nạp ngân sách (Refill) tự hỏi xác nhận chu kỳ mới, tự cộng thu nhập thêm trong tháng, cộng tiền dư / hỏi trừ nợ tháng sau, **giữ Streak 30 ngày mở Plus miễn phí 7 ngày** (ẩn Streak khi đang dùng thử), nhập khoản đã chi giữa tháng, tự đọc 6 ngân hàng/ví VN (chặn OTP), Khoảng dừng trước lúc chuyển khoản/QR & Cân bằng `00:00`. |
| **SafeSpend Plus** | `15.000đ / tháng` | Toàn bộ **Free** + **Burn-rate theo ngày nạp ngân sách (Refill)** hiển thị dư nợ `>100%` + **Tự động trích đề xuất `10%` tiết kiệm** + **Home Screen Widget**. |
| **SafeSpend Pro** | `99.000đ` trọn đời | Mở khóa toàn bộ **Plus vĩnh viễn** + **Hũ tiết kiệm mục tiêu** (trừ vào Burn-rate & cảnh báo hụt quỹ) + **Xuất báo cáo chi tiêu (CSV / Text)**. |

### 6.2 Cấu trúc mã nguồn chính
- [`index.html`](index.html) — **Landing Page sản phẩm SafeSpend** (Vấn đề → Giải pháp UVP → Bảng giá 3 gói → Tải APK + SHA-256 + hướng dẫn Play Protect → Phễu Thị trường & BMC → Link Google Form khảo sát ngoài app).
- [`prototype-preview.html`](prototype-preview.html) — **Bản Demo tương tác 4 tab** (`Tổng quan → Lịch sử → Nâng cấp → Cài đặt`) kèm bảng mô phỏng demo (`+ / - tiền` tùy nhập, qua ngày mới `00:00`, qua tháng mới Refill, `+30 ngày` qua chu kỳ mới & tự động mở thử Plus 7 ngày, nút xuất CSV làm mờ khi chưa có Pro).
- [`releases/SafeSpend.apk`](releases/SafeSpend.apk) — **Bản cài đặt Android Release v2.3-MVP đã ký (R8, `2.342.060` bytes)**.
  - **SHA-256 APK:** `F6AD6D660F686E1F7FCB82651D5E443F208BCF2F053026BBE11C9DCCCC1BC4A5`
  - **Signer Cert SHA-256:** `526636a04b1e198e9aa9ee1e9ae9fbfc004bd6227e8e07739233959a189b4677` (`CN=SafeSpend MVP, OU=CH2021, O=HUST`)
- [`SafeSpendAndroid/`](SafeSpendAndroid) — **Ứng dụng Android gốc** (`com.dmst.luongngay`, Kotlin + Jetpack Compose + Material 3, `minSdk = 28`, `targetSdk = 35`):
  - `domain/NotificationParser.kt` — Bộ lọc chặn OTP/tin rác & trích xuất biến động số dư `6` ngân hàng/ví VN (`Vietcombank`, `VietinBank iPay`, `BIDV SmartBanking`, `Techcombank`, `MB Bank`, `MoMo`), hỗ trợ chữ hoa `Đ/VNĐ` và các câu thông báo có từ đệm.
  - `domain/BudgetCalculator.kt` — Tính Pin ngày, gộp `fixedCostsVnd`, tự cộng thu nhập thêm `cycleExtraIncomeVnd`, chuyển tiền dư / hỏi trừ nợ & hỏi xác nhận Refill chu kỳ mới, Burn-rate không giới hạn trần `100%` (cảnh báo dư nợ), đề xuất tiết kiệm `10%` & cơ chế Streak `30 ngày` mở Plus miễn phí `7 ngày` (ẩn Streak khi đang dùng thử).
  - `ui/components/VndMoneyField.kt` — Ô nhập tiền tự động thêm dấu chấm phân cách hàng nghìn (`1.500.000đ`).
  - `data/BudgetRepository.kt` — Lưu trữ cục bộ `100%` (`SharedPreferences`), khởi tạo lịch sử rỗng, quản lý gói `Free / Plus / Pro` + dùng thử Plus 7 ngày từ Streak, xử lý `resolvePendingDebt`, `dismissRefillConfirmPrompt`, Hũ tiết kiệm mục tiêu, xuất CSV & hàm `resetAllDataToFreshInstall`.
  - `service/BankNotificationListenerService.kt`, `service/BankAppMonitorService.kt`, `notification/FloatingPauseBanner.kt`, `notification/CognitivePauseNotifier.kt` — Tự động đọc thông báo ngân hàng, báo số dư an toàn sau mỗi giao dịch & bật thẻ nổi 2 nút ở mép trên trước lúc quét QR.
  - `widget/FinancialBatteryWidgetProvider.kt` & `worker/MidnightRecalibrationWorker.kt` — Widget màn hình chính (mở khóa ở Plus/Pro/Trial) & lịch cân bằng `00:05`.
  - `ui/screens/` — `OnboardingScreen.kt` (2 bước), `HomeDashboardScreen.kt` (`Tổng quan`), `HistoryScreen.kt` (`Lịch sử`, nút xuất CSV làm mờ dẫn sang tab Nâng cấp khi chưa có Pro), `UpgradeScreen.kt` (`Nâng cấp`), `SettingsScreen.kt` (`Cài đặt` + danh sách ngân hàng info + nút Reset từ đầu).
  - `app/src/test/java/com/dmst/luongngay/BudgetAndParserTest.kt` — Bộ **15 Unit Tests** kiểm chứng logic tính toán, tự cộng thu nhập, chuyển tiền dư / xác nhận Refill / dư nợ >100%, thưởng Streak 30 ngày → Plus 7 ngày, tiết kiệm 10%, chi giữa tháng, lọc Regex đa định dạng và phân quyền 3 gói.

### 6.3 Hướng dẫn cài đặt APK (Google Play Protect), bật GitHub Pages & Build từ mã nguồn
1. **Cài đặt `SafeSpend.apk` trên điện thoại Android 9.0+:**
   - Tải trực tiếp [`releases/SafeSpend.apk`](releases/SafeSpend.apk) (hoặc tải từ Landing Page).
   - Vì APK chưa phân phối qua Google Play Store và có yêu cầu quyền đọc thông báo/hiển thị thẻ nổi, **Google Play Protect** có thể hiện cảnh báo nguồn ngoài. Bấm **Chi tiết khác (More details) → Vẫn cài đặt (Install anyway)**.
   - *Lộ trình sản phẩm thật:* Đưa lên **Google Play Console (Internal Testing → Production)** để người dùng cài đặt trực tiếp không gặp cảnh báo.
2. **Bật Landing Page trên GitHub Pages:**
   - Vào **Settings → Pages** trên repo GitHub `AppQuanLyTaiChinhCaNhan_DMST`, chọn **Deploy from a branch** (`main`, `/ (root)`).
3. **Build `.APK` Release đã ký từ mã nguồn:**
   - Mở thư mục `SafeSpendAndroid/` bằng Android Studio (JDK 17/21, Android SDK 35).
   - Chạy kiểm thử & build: `.\gradlew.bat testDebugUnitTest assembleRelease` *(nếu chưa có `keystore.properties`, Gradle tự động fallback sang debug key).*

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
2. *Thói quen thanh toán:* Mỗi ngày bạn **thanh toán không tiền mặt** (chuyển khoản ngân hàng, quét mã QR, ví điện tử) khoảng bao nhiêu lần?
3. *Vấn đề thực tế:* Trong 3 tháng gần đây, bạn có từng bị thiếu tiền sinh hoạt vào tuần cuối tháng không? Nguyên nhân chính là gì?
4. *Cách xử lý hiện tại:* Bạn đã từng dùng app quản lý chi tiêu hoặc ghi chú trên điện thoại chưa? Nếu đã bỏ, lý do bạn dừng là gì?
5. *Rào cản bảo mật & quảng cáo:* Bạn cảm thấy thế nào nếu một ứng dụng yêu cầu liên kết tài khoản ngân hàng hoặc chèn quảng cáo so với việc SafeSpend xử lý 100% cục bộ trên máy, chặn OTP và không quảng cáo?
6. *Phản ứng với SafeSpend:* Khi mở app ngân hàng chuẩn bị thanh toán không tiền mặt (hiện thẻ nổi số dư an toàn) và ngay sau giao dịch nhận thông báo số dư an toàn còn lại, điều đó có giúp bạn kiểm soát chi tiêu tốt hơn không?
7. *Định giá Freemium:* Với gói **Free (`0đ`)** đủ tính năng lõi, bạn có sẵn sàng nâng cấp gói **Plus (`15.000đ/tháng`)** hoặc **Pro (`99.000đ` trọn đời)** để dùng Burn-rate theo chu kỳ Refill, tự động trích 10% tiết kiệm, Widget, Hũ mục tiêu cảnh báo và Xuất CSV không? Vì sao?
8. *Góp ý cải tiến:* Điều gì ở SafeSpend khiến bạn thích nhất, và bạn muốn sửa/thêm tính năng nào để dùng hằng ngày?

### 8.2 Tổng hợp kết quả khảo sát khách hàng thực tế (`n = 21` sinh viên — ẩn danh thông tin cá nhân)

> *Nguồn:* Google Form khảo sát của **Nhóm 5 Tỷ Phú Tương Lai** (`https://forms.gle/4bzTLJbpKd2ddiGg8`, thu thập ngày `15/12/2026`, `n = 21` câu trả lời hợp lệ; toàn bộ email và họ tên người tham gia được ẩn danh khi công bố công khai).

| Nhóm chỉ số | Kết quả tổng hợp từ `21` sinh viên |
| :--- | :--- |
| **Nơi sinh sống & hình thức ở** | `18/21` (`85,7%`) đang học tại Hà Nội (`8/21 = 38,1%` thuê trọ/KTX tự lập; `10/21 = 47,6%` ở cùng gia đình tại HN); `3/21` (`14,3%`) tại tỉnh/TP khác. |
| **Thanh toán không tiền mặt** | `20/21` (**`95,2%`**) dùng thanh toán không tiền mặt (`19/21 = 90,5%` chuyển khoản/VietQR ngân hàng; `11/21 = 52,4%` dùng ví điện tử; chỉ `1/21 = 4,8%` thuần tiền mặt). |
| **Tần suất hụt tiền cuối tháng** | `16/21` (**`76,2%`**) từng hụt tiền: `4/21` (`19,0%`) hầu như tháng nào cũng gặp; `3/21` (`14,3%`) khá thường xuyên (`4–7 th/năm`); `9/21` (`42,9%`) thỉnh thoảng (`1–3 th/năm`); `5/21` (`23,8%`) chưa từng gặp. |
| **Thói quen ghi chép hiện tại** | `13/21` (`61,9%`) không ghi chép gì; `6/21` (`28,6%`) ghi chép thủ công (Notes/Excel/Google Sheets); `2/21` (`9,5%`) dùng app chuyên dụng. |
| **Mức độ đồng ý đọc TB cục bộ** | `12/21` (`57,1%`) đồng ý nếu xử lý `100%` cục bộ không OTP (`6/21`) hoặc có xác thực uy tín/kiểm định (`6/21`); `3/21` (`14,3%`) chọn nhập số dư thủ công; `6/21` (`28,6%`) không đồng ý. |
| **Mức sẵn sàng chi trả (WTP)** | `15/21` (`71,4%`) chọn Free (`14` chấp nhận bản miễn phí + `1` không trả phí); `2/21` (**`9,5%`**) chọn gói tháng Plus (`15k–25k/tháng`); `4/21` (**`19,0%`**) chọn gói trọn đời Pro (`59k–99k/lần`). Tổng WTP trả phí: **`28,6%` (`6/21`)**. |

<details>
<summary>Xem bảng phân rã ẩn danh 21 phiếu khảo sát (SV #01 – SV #21)</summary>

| Mã | Khu vực / Hình thức ở | Ngân sách/tháng | Thanh toán không tiền mặt? | Từng hụt tiền cuối tháng? | Cách quản lý hiện tại | Cấp quyền đọc TB cục bộ | Gói chi trả kỳ vọng |
| :---: | :--- | :---: | :---: | :--- | :--- | :--- | :--- |
| `SV #01` | HN • Thuê trọ / KTX | `10.000.000đ` | Có (CK / VietQR) | Hầu như mọi tháng | Không ghi chép | Không đồng ý | Free |
| `SV #02` | HN • Cùng gia đình | `< 2.000.000đ` | Có (CK / QR / Ví) | Chưa bao giờ | Ghi thủ công | Chỉ nhập thủ công | Free |
| `SV #03` | Tỉnh/TP khác | `2tr – 3,5tr` | Có (CK / QR / Ví) | Chưa bao giờ | Ghi thủ công | Đồng ý nếu cục bộ | Free |
| `SV #04` | HN • Cùng gia đình | `< 2.000.000đ` | Không (Tiền mặt) | Hầu như mọi tháng | Không ghi chép | Đồng ý nếu cục bộ | Free |
| `SV #05` | HN • Cùng gia đình | `3,5tr – 5tr` | Có (CK / QR / Ví) | Khá thường xuyên | Không ghi chép | Chỉ nhập thủ công | Free |
| `SV #06` | HN • Thuê trọ / KTX | `> 5.000.000đ` | Có (CK / VietQR) | Chưa bao giờ | Không ghi chép | Không đồng ý | Free |
| `SV #07` | HN • Cùng gia đình | `< 2.000.000đ` | Có (CK / VietQR) | Thỉnh thoảng | Không ghi chép | Đồng ý nếu kiểm định uy tín | Free |
| `SV #08` | Tỉnh/TP khác (ở nhà HN) | `< 2.000.000đ` | Có (CK / VietQR) | Khá thường xuyên | Không ghi chép | Đồng ý nếu kiểm định uy tín | **Pro trọn đời** |
| `SV #09` | HN • Thuê trọ / KTX | `> 5.000.000đ` | Có (CK / QR / Ví) | Thỉnh thoảng | Không ghi chép | Đồng ý nếu cục bộ | Free |
| `SV #10` | HN • Cùng gia đình | `> 5.000.000đ` | Có (CK / VietQR) | Hầu như mọi tháng | Không ghi chép | Chỉ nhập thủ công | Free (Không trả phí) |
| `SV #11` | HN • Thuê trọ / KTX | `> 5.000.000đ` | Có (CK / QR / Ví) | Thỉnh thoảng | Không ghi chép | Không đồng ý | **Pro trọn đời** |
| `SV #12` | HN • Cùng gia đình | `2tr – 3,5tr` | Có (Ví điện tử) | Thỉnh thoảng | Ghi thủ công | Đồng ý nếu kiểm định uy tín | **Pro trọn đời** |
| `SV #13` | HN • Cùng gia đình | `< 2.000.000đ` | Có (CK / VietQR) | Thỉnh thoảng | Không ghi chép | Đồng ý nếu kiểm định uy tín | Free |
| `SV #14` | HN • Cùng gia đình | `3,5tr – 5tr` | Có (CK / QR / Ví) | Chưa bao giờ | Không ghi chép | Không đồng ý | Free |
| `SV #15` | HN • Thuê trọ / KTX | `2tr – 3,5tr` | Có (CK / QR / Ví) | Hầu như mọi tháng | App (Money Lover/MISA) | Đồng ý nếu cục bộ | **Plus theo tháng** |
| `SV #16` | HN • Cùng gia đình | `< 2.000.000đ` | Có (CK / VietQR) | Thỉnh thoảng | Không ghi chép | Đồng ý nếu kiểm định uy tín | Free |
| `SV #17` | HN • Thuê trọ / KTX | `2tr – 3,5tr` | Có (CK / QR / Ví) | Chưa bao giờ | App (Money Lover/MISA) | Đồng ý nếu kiểm định uy tín | **Pro trọn đời** |
| `SV #18` | HN • Cùng gia đình | `< 2.000.000đ` | Có (CK / QR / Ví) | Thỉnh thoảng | Ghi thủ công | Đồng ý nếu cục bộ | Free |
| `SV #19` | HN • Thuê trọ / KTX | `3,5tr – 5tr` | Có (CK / QR / Ví) | Khá thường xuyên | Không ghi chép | Không đồng ý | Free |
| `SV #20` | Tỉnh/TP khác | `< 2.000.000đ` | Có (CK / QR / Ví) | Thỉnh thoảng | Ghi thủ công | Không đồng ý | **Plus theo tháng** |
| `SV #21` | HN • Thuê trọ / KTX | `2tr – 3,5tr` | Có (CK / VietQR) | Thỉnh thoảng | Ghi thủ công | Đồng ý nếu cục bộ | Free |

</details>

### 8.3 Checklist minh chứng đính kèm Phụ lục báo cáo Word
- [ ] Ảnh chụp giao diện SafeSpend (4 tab: Tổng quan, Lịch sử, Nâng cấp, Cài đặt & Thẻ nổi trước QR + Thông báo sau giao dịch)
- [ ] Link Landing Page đã bật GitHub Pages (`index.html`) và Link Google Form khảo sát
- [ ] Bảng câu hỏi và câu trả lời gốc của tối thiểu `20` khách hàng thật
- [ ] Biểu đồ tổng hợp kết quả khảo sát & dữ liệu phản hồi cải tiến sản phẩm
