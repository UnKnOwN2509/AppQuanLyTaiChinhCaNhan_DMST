# SafeSpend — Trợ lý Quản lý Chi tiêu Không Tiền Mặt cho Sinh viên

## Truy cập nhanh

- 🔗 **Trang giới thiệu & Tải file cài đặt Android (`SafeSpend.apk`):** https://unknown2509.github.io/AppQuanLyTaiChinhCaNhan_DMST/
- 💻 **Bản Demo tương tác 4 Tab trên trình duyệt (nếu bạn dùng iOS hoặc muốn test nhanh):** https://unknown2509.github.io/AppQuanLyTaiChinhCaNhan_DMST/mvp-preview.html

> **Đổi mới Sáng tạo và Khởi nghiệp (Đại học Bách khoa Hà Nội)**  
> **Nhóm thực hiện:** Nhóm 5 Tỷ Phú Tương Lai  
> **Tải file cài đặt Android (Signed R8 • ~2.34 MB):** [`releases/SafeSpend.apk`](releases/SafeSpend.apk)  
> **Landing Page sản phẩm (GitHub Pages):** `https://unknown2509.github.io/AppQuanLyTaiChinhCaNhan_DMST/`  
> **MVP tương tác 4 tab trên trình duyệt:** [`mvp-preview.html`](mvp-preview.html)  
> **Link Google Form khảo sát nhu cầu khách hàng:** https://forms.gle/4bzTLJbpKd2ddiGg8  
> **Link Google Form phản hồi & cải tiến MVP:** https://forms.gle/QLikFDRz46Z4yjrYA

> *Ghi chú:* Tài liệu được cấu trúc theo **8 mục chuẩn của Báo cáo Dự án Đổi mới Sáng tạo & Khởi nghiệp (HUST)**.

## Phụ lục báo cáo

| Hạng mục theo yêu cầu giảng viên | Thành phần / Tài liệu | Liên kết nhanh |
| :--- | :--- | :--- |
| **1. Mô tả thực trạng & dữ liệu nhu cầu** | Phân tích 4 câu hỏi trọng tâm + số liệu thứ cấp (QR/Gen Z) & khảo sát sơ cấp (`n = 21`) | [Mục 1](#1-mô-tả-thực-trạng-vấn-đề) |
| **2. Nội dung ý tưởng & Giải pháp UVP** | Pin tài chính ngày, tiền kiểm không tiền mặt, bảng so sánh đối thủ | [Mục 2](#2-nội-dung-ý-tưởng) |
| **3. Phân tích thị trường & TAM – SAM – SOM** | Chân dung khách hàng, định giá Plus/Pro & quy mô VNĐ/năm | [Mục 3](#3-phân-tích-thị-trường) |
| **4. Mô hình kinh doanh (BMC — 9 cấu phần)** | Sơ đồ & bảng chi tiết 9 cấu phần Business Model Canvas | [Mục 4](#4-mô-hình-kinh-doanh-business-model-canvas) |
| **5. Đội ngũ thực hiện & Chuyên gia** | Phân công thành viên nhóm & chuyên gia lĩnh vực cần tham vấn | [Mục 5](#5-đội-ngũ-thực-hiện) |
| **6. Sản phẩm MVP & Kiểm chứng MVP** | APK R8, Web MVP 4 tab, 15 Unit Tests, lộ trình `v2.0→v2.3` & kiểm chứng thực địa (`n = 8`) | [Mục 6](#6-mvp-sản-phẩm-khả-dụng-tối-thiểu) • [`SafeSpend.apk`](releases/SafeSpend.apk) |
| **7. Landing Page giới thiệu sản phẩm** | Trang giới thiệu tổng quan, hướng dẫn Play Protect, bảng giá & BMC | [`index.html`](index.html) |
| **8. Tài liệu tham khảo** | Giáo trình khởi nghiệp, báo chí VietQR/QR & thống kê Bộ GD&ĐT | [Mục 7](#7-tài-liệu-tham-khảo) |
| **9. Khảo sát khách hàng (Phụ lục `n = 21`)** | 16 câu hỏi gốc, tổng hợp tỷ lệ `%` & bảng câu trả lời chi tiết 21 khách hàng độc lập (ẩn danh) | [Mục 8](#8-khảo-sát-khách-hàng) • [Google Form](https://forms.gle/4bzTLJbpKd2ddiGg8) |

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
- **Số liệu thứ cấp (báo cáo ngành ngân hàng, thanh toán số & hành vi chi tiêu giới trẻ tại Việt Nam):**
  - **9 tháng đầu năm 2025:** Thanh toán không dùng tiền mặt qua mã QR đạt hơn **`337 triệu` giao dịch** với giá trị hơn **`288 nghìn tỷ đồng`**, tăng **`61,63%` về số lượng** và **`150,67%` về giá trị** so với cùng kỳ năm 2024 *(Báo Nhân Dân dẫn số liệu Vụ Thanh toán — NHNN & NAPAS, 11/2025)* `[4]`.
  - **10 tháng đầu năm 2025:** Giao dịch qua hệ thống **VietQR** đạt khoảng **`3,6 tỷ` giao dịch** (**tăng `>52%`**) với tổng giá trị **`9,2 triệu tỷ đồng`** (**tăng `85%`**), cùng gần **`90 triệu` tài khoản Mobile Banking** sử dụng thường xuyên *(Tin nhanh Chứng khoán dẫn nguồn NAPAS & NHNN, 11/2025)* `[5]`.
  - **Độ phủ trong tiêu dùng hằng ngày:** Mã QR đã phổ biến từ siêu thị, quán cà phê đến hàng quán vỉa hè, chợ dân sinh, thay thế dần tiền mặt trong các khoản chi nhỏ lẻ hằng ngày *(Báo Công Thương, 11/2025)* `[6]` — cũng là các điểm chạm chi tiêu thường xuyên nhất của sinh viên.
  - **Thực trạng chi tiêu thiếu hợp lý ở người trẻ / Gen Z:** Theo bài viết *"Gen Z: Mới hơn giữa tháng đã sạch tiền tiêu!"* trên **Báo Tuổi Trẻ (26/09/2025)** `[8]` (dẫn khảo sát trên `1.500` người dùng Gen Z của ứng dụng tài chính Step), có **`41%` Gen Z cho biết gần như hết sạch tiền mỗi tháng và không có tích lũy** (chỉ `22%` cảm thấy ổn định tài chính), xuất phát từ áp lực chi phí sinh hoạt và xu hướng tiêu dùng theo mạng xã hội.
- **Số liệu sơ cấp từ khảo sát thực tế của nhóm (`n = 21` khách hàng độc lập — đã loại trừ thành viên nhóm để bảo đảm khách quan; `85,7%` đang học tại Hà Nội và `38,1%` thuê trọ/KTX tự lập tại Hà Nội):**
  - **`95,2%`** (`20/21`) sử dụng **thanh toán không tiền mặt** hằng ngày (`85,7%` chuyển khoản / quét mã VietQR ngân hàng; `61,9%` dùng ví điện tử; chỉ `4,8%` thuần tiền mặt).
  - **`76,2%`** (`16/21`) từng rơi vào cảnh đầu tháng chi thoải mái, tuần cuối tháng hụt tiền (`19,0%` hầu như tháng nào cũng gặp; `14,3%` gặp `4–7 tháng/năm`; `42,9%` gặp `1–3 tháng/năm`).
  - **`61,9%`** (`13/21`) hiện **không ghi chép gì** (chỉ thỉnh thoảng mở app ngân hàng xem số dư); `23,8%` (`5/21`) ghi chép thủ công (Notes/Excel/Google Sheets) nhưng dễ quên khi chi nhiều khoản nhỏ lẻ; `14,3%` (`3/21`) dùng app chuyên dụng.
  - **`57,1%`** (`12/21`) sẵn sàng cấp quyền đọc thông báo biến động số dư **nếu app xử lý cục bộ hoàn toàn không cần mật khẩu/OTP (`28,6%`) hoặc có xác thực uy tín (`28,6%`)**, thêm `14,3%` (`3/21`) sẵn sàng dùng chế độ nhập số dư đầu kỳ thủ công.
  - **`28,6%`** (`6/21`) bày tỏ sẵn sàng cân nhắc mức phí đề xuất nếu app giúp tiết kiệm `300.000–500.000đ/tháng` (`9,5%` chọn gói tháng `15.000–25.000đ/tháng`; `19,0%` chọn gói mở khóa trọn đời `59.000–99.000đ/lần` — dùng để kiểm chứng định tính mức giá).

---

## 2. Nội dung ý tưởng

### a. Ý tưởng cốt lõi: Sản phẩm là gì?
**SafeSpend** là ứng dụng Android xử lý **100% cục bộ (Offline-first, không quảng cáo, không gửi dữ liệu lên máy chủ)** giúp chuyển hóa khoản ngân sách đầu tháng của sinh viên thành **"Pin tài chính theo ngày"**, kết hợp **thẻ nổi nhắc nhẹ trước khi thanh toán không tiền mặt (chuyển khoản / quét QR)**, **thông báo số dư an toàn ngay sau mỗi giao dịch** và **tự động cân bằng không phán xét** vào `00:00` ngày hôm sau.

### b. Giải pháp mới ở đâu? Khác biệt gì? (UVP)
Thay vì làm một "cuốn sổ kế toán hậu kiểm" (chỉ thống kê sau khi tiền đã mất), **SafeSpend** đặt trọng tâm vào **tiền kiểm hành vi trước khi thanh toán không tiền mặt & phản hồi số dư an toàn tức thì** với 4 khác biệt cốt lõi:

| Tiêu chí | SafeSpend (MVP) | App ghi chép truyền thống (SPENDEE, MISA...) | Safe to Spend 365 / one sec |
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

### 3.3 Ước tính quy mô thị trường (`TAM – SAM – SOM`) theo chuẩn ngành & giá trị VNĐ

**Giải thích phương pháp & giả định tính toán** *(kết hợp Top-down và Bottom-up `A × B × C` theo bài giảng CH2021)*:
- **Không suy rộng từ mẫu khảo sát nhỏ:** Khảo sát `n = 21` người chỉ dùng để kiểm chứng định tính vấn đề và mức giá chấp nhận được (`Plus 15.000đ/tháng`, `Pro 99.000đ` trọn đời), **không** dùng tỷ lệ ý định trả phí từ mẫu nhỏ này để nhân quy mô thị trường toàn quốc vì sẽ gây sai lệch thổi phồng.
- **Áp dụng chuẩn tỷ lệ chuyển đổi ngành ứng dụng Freemium (`2%–5%`, chọn mức thận trọng `3%`):** Theo thông lệ ứng dụng tiện ích di động Freemium, tỷ lệ người cài đặt chuyển sang trả phí thực tế đạt khoảng `2%–5%`. Nhóm chọn mức thận trọng **`3%`**, trong đó ước tính cơ cấu người trả phí gồm **`1%` gói Plus** (`15.000đ × 12 tháng = 180.000đ/năm`) và **`2%` gói Pro** (`99.000đ` mua 1 lần trong năm đầu).
- **Doanh thu bình quân trên mỗi khách hàng trả phí năm đầu (`B × C`):** `(1/3 × 180.000đ) + (2/3 × 99.000đ) = 126.000 VNĐ / khách hàng trả phí / năm` *(tương đương ARPU bình quân `3.780 VNĐ / người cài đặt / năm` ở mức chuyển đổi `3%`)*.

| Chỉ số | Định nghĩa & Công thức quy đổi (`A × B × C`) | Quy mô ước tính (VNĐ/năm) |
| :--- | :--- | :--- |
| **TAM** *(Total Addressable Market)* | Toàn bộ SV ĐH–CĐ tại Việt Nam có sử dụng thanh toán không tiền mặt: từ thống kê Bộ GD&ĐT năm học 2024–2025 đạt `2.068.522` SV đại học `[7]` (tổng ĐH–CĐ `~2,2 triệu` SV × `~91–95%` không tiền mặt ≈ `2,0 triệu` SV) × tỷ lệ chuyển đổi chuẩn ngành `3%` = `60.000` KH trả phí (`20.000` Plus + `40.000` Pro) × `126.000 VNĐ/năm`. | **`~7,56 tỷ VNĐ / năm`** |
| **SAM** *(Serviceable Available Market)* | Sinh viên ĐH–CĐ tại Hà Nội dùng thiết bị Android & thanh toán không tiền mặt: ước tính `~650.000` SV tại Hà Nội × `~65%` thị phần Android tại VN × `~95%` không tiền mặt ≈ `400.000` SV × `3%` chuẩn ngành = `12.000` KH trả phí (`4.000` Plus + `8.000` Pro) × `126.000 VNĐ/năm`. | **`~1,51 tỷ VNĐ / năm`** |
| **SOM** *(Serviceable Obtainable Market)* | Mục tiêu năm 1–2 tại cụm các trường ĐH lớn ở Hà Nội (Bách – Kinh – Xây và khu vực lân cận): tiếp cận **`10.000` SV cài đặt app** × tỷ lệ chuyển đổi thực `3%` = **`300` KH trả phí** (`100` Plus × `180.000đ` + `200` Pro × `99.000đ` = `18,0 tr + 19,8 tr`). | **`~37,8 triệu VNĐ / năm`** |

---

## 4. Mô hình kinh doanh (Business Model Canvas)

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

| STT | Trụ cột | Cấu phần BMC | Nội dung cụ thể của SafeSpend |
| :---: | :--- | :--- | :--- |
| **1** | Khách hàng | **Phân khúc khách hàng (CS)** | **Chính:** Sinh viên ĐH sống tự lập (Free & nâng cấp Plus/Pro). **Thứ cấp:** Phụ huynh có con học xa nhà; người mới đi làm. |
| **2** | Khách hàng | **Quan hệ khách hàng (CR)** | Tự phục vụ 1 chạm không cần tạo tài khoản; phản hồi tích cực không phán xét; cộng đồng trải nghiệm tại KTX/CLB. |
| **3** | Khách hàng | **Kênh phân phối (CH)** | Google Play Store (Internal Testing → Production), Landing Page GitHub Pages, `SafeSpend.apk`, kênh CLB sinh viên. |
| **4** | Sản phẩm | **Giải pháp giá trị (VP)** | Biết giới hạn tiêu hôm nay trước khi thanh toán không tiền mặt; báo số dư an toàn sau giao dịch; 100% cục bộ 0 quảng cáo; cân bằng `00:00`. |
| **5** | Hạ tầng | **Hoạt động chính (KA)** | Bảo trì bộ lọc Regex cho 6 ngân hàng/ví VN; tối ưu thông báo trên nhiều dòng máy Android; cải tiến UX theo phản hồi. |
| **6** | Hạ tầng | **Nguồn lực chính (KR)** | Ứng dụng Android (Kotlin + Jetpack Compose) Offline-first, bộ 15 Unit Tests tự động, đội ngũ 5 thành viên & khảo sát thực tế. |
| **7** | Hạ tầng | **Đối tác chính (KP)** | CLB/Đoàn trường ĐH, BQL KTX; chuyên gia tài chính cá nhân, bảo mật di động & UX *(sẽ tham vấn khi triển khai thực tế)*. |
| **8** | Tài chính | **Cấu trúc chi phí (C$)** | Chi phí server `~0đ` (100% cục bộ trên máy); chi phí phát triển, phí Google Play Console & truyền thông campus. |
| **9** | Tài chính | **Dòng doanh thu (R$)** | **Thuần Freemium (0 quảng cáo):** **Free** `0đ` (Streak 30 ngày mở Plus 7 ngày); **Plus** `15.000đ/tháng` (Burn-rate Refill, trích `10%`, Widget); **Pro** `99.000đ` trọn đời (Plus vĩnh viễn + Hũ mục tiêu + Xuất CSV). |

---

## 5. Đội ngũ thực hiện

### 5.1 Thành viên nhóm & Phân công nhiệm vụ *(Nhóm 5 Tỷ Phú Tương Lai — 5 thành viên)*

| STT | MSSV | Họ và tên | Vai trò | Đóng góp | Nhiệm vụ chính |
| :---: | :--- | :--- | :--- | :---: | :--- |
| 1 | `20233938` | Đỗ Đức Thiện | Nhóm trưởng, Báo cáo & Thị trường | `32%` | Chủ trì viết báo cáo; phối hợp lập biểu mẫu khảo sát thị trường, vận động bạn bè điền và thu thập số liệu (cùng Thành); tham gia thử nghiệm, cải tiến MVP từ `v2.0` lên `v2.3`. |
| 2 | `20233935` | Nguyễn Chí Thành | Ý tưởng SP & Phát triển MVP | `32%` | Lên ý tưởng sản phẩm SafeSpend; phát triển MVP (Android & Web Demo 4 tab); lập biểu mẫu khảo sát kiểm chứng sản phẩm, vận động bạn bè trải nghiệm và thu thập số liệu thực địa (cùng Thiện); phối hợp viết báo cáo. |
| 3 | `202413363` | Nguyễn Hoàng Hiệp | Hỗ trợ khảo sát thị trường | `12%` | Tham gia lập biểu mẫu khảo sát thị trường ban đầu (không thu thập minh chứng thực tế). |
| 4 | `202520830` | Trần Thanh Nam | Thiết kế Figma & Pitching | `12%` | Thiết kế giao diện ứng dụng trên Figma; thực hiện thuyết trình (Pitching). |
| 5 | `202517903` | Nguyễn Ngọc Tiến Nhật | Slide & Phác thảo thị trường | `12%` | Phác thảo sơ bộ `TAM – SAM – SOM` ban đầu; thiết kế slide Mock Pitching và slide Pitching. |

### 5.2 Định hướng tham vấn chuyên gia trong tương lai

> *Ghi chú thực tế:* Trong phạm vi học phần CH2021 hiện tại, nhóm **chưa thực hiện tham vấn trực tiếp với chuyên gia**. Tuy nhiên, nếu tiếp tục phát triển và đưa sản phẩm ra thực tiễn sau môn học, nhóm xác định **sẽ cần tham vấn kỹ lưỡng** các chuyên gia thuộc 3 lĩnh vực sau:

1. **Chuyên gia Tài chính cá nhân / Tâm lý học hành vi:** Hiệu chỉnh ngưỡng cảnh báo Pin (`50%`, `20%`), câu từ khoảng dừng không phán xét và cấu trúc gói Plus/Pro phù hợp với thu nhập sinh viên.
2. **Chuyên gia Bảo mật di động & Pháp lý dữ liệu (Nghị định 13/2023/NĐ-CP):** Kiểm định cơ chế `NotificationListenerService` xử lý cục bộ và hoàn thiện hồ sơ xét duyệt quyền nhạy cảm trên Google Play Console.
3. **Chuyên gia Growth / EdTech cho sinh viên:** Tối ưu chiến lược tiếp cận và tăng trưởng người dùng tại các trường đại học.

---

## 6. MVP (Sản phẩm khả dụng tối thiểu)

### 6.1 Thiết kế MVP & Phân tầng tính năng thực tế
App Android **SafeSpend** và bản mô phỏng [`mvp-preview.html`](mvp-preview.html) được thiết kế như một sản phẩm người dùng thực thụ (bỏ các tab kỹ thuật/nội bộ, khởi tạo **lịch sử giao dịch hoàn toàn trống** và có nút **Reset lại từ đầu** trong `Cài đặt` để giảng viên kiểm thử mới tinh):

| Gói | Mức giá | Tính năng |
| :--- | :--- | :--- |
| **SafeSpend Free** | `0đ` trọn đời | Pin tài chính ngày, gộp 1 khoản chi cố định, ngày nạp ngân sách (Refill) tự hỏi xác nhận chu kỳ mới, tự cộng thu nhập thêm trong tháng, cộng tiền dư / hỏi trừ nợ tháng sau, **giữ Streak 30 ngày mở Plus miễn phí 7 ngày** (ẩn Streak khi đang dùng thử), nhập khoản đã chi giữa tháng, tự đọc 6 ngân hàng/ví VN (chặn OTP), Khoảng dừng trước lúc chuyển khoản/QR & Cân bằng `00:00`. |
| **SafeSpend Plus** | `15.000đ / tháng` | Toàn bộ **Free** + **Burn-rate theo ngày nạp ngân sách (Refill)** hiển thị dư nợ `>100%` + **Tự động trích đề xuất `10%` tiết kiệm** + **Home Screen Widget**. |
| **SafeSpend Pro** | `99.000đ` trọn đời | Mở khóa toàn bộ **Plus vĩnh viễn** + **Hũ tiết kiệm mục tiêu** (trừ vào Burn-rate & cảnh báo hụt quỹ) + **Xuất báo cáo chi tiêu (CSV / Text)**. |

### 6.2 Cấu trúc mã nguồn chính
- [`index.html`](index.html) — **Landing Page sản phẩm SafeSpend** (Vấn đề → Giải pháp UVP → Bảng giá 3 gói → Tải APK + SHA-256 + hướng dẫn Play Protect → Phễu Thị trường & BMC → Link Google Form phản hồi MVP).
- [`mvp-preview.html`](mvp-preview.html) — **Bản MVP tương tác 4 tab** (`Tổng quan → Lịch sử → Nâng cấp → Cài đặt`) kèm bảng mô phỏng demo (`+ / - tiền` tùy nhập, qua ngày mới `00:00`, qua tháng mới Refill, `+30 ngày` qua chu kỳ mới & tự động mở thử Plus 7 ngày, nút xuất CSV làm mờ khi chưa có Pro).
- [`releases/SafeSpend.apk`](releases/SafeSpend.apk) — **Bản cài đặt Android Release v2.3-MVP (R8, `2.342.060` bytes)**.
  - **SHA-256 APK:** `5E65DBD0DEBD99039E2E760CAD8FBF315A37181D38659695619BD517D143EECF`
  - **Signer Cert SHA-256:** `2513c5a5fc7c0666fc9e37cfaf08fbc70e5e4e003abab639bd6d5c0579e2b2ba` (`C=US, O=Android, CN=Android Debug`)
- [`SafeSpendAndroid/`](SafeSpendAndroid) — **Ứng dụng Android gốc** (`com.dmst.luongngay`, Kotlin + Jetpack Compose + Material 3, `minSdk = 28`, `targetSdk = 35`):
  - `domain/NotificationParser.kt` — Bộ lọc chặn OTP/tin rác & trích xuất biến động số dư **OTT + SMS** cho `6` ngân hàng/ví VN (`Vietcombank`, `VietinBank iPay`, `BIDV SmartBanking`, `Techcombank`, `MB Bank`, `MoMo`), hỗ trợ mẫu chuyển tiền MoMo/liên ngân hàng, chống trùng cùng ngân hàng `60s` (`isDuplicateTransaction`) & giữ nguyên hai giao dịch chéo ngân hàng trên cùng máy.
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

### 6.4 Quá trình cải tiến (`v2.0 → v2.3`) & Kiểm chứng MVP với khách hàng

#### a. Lộ trình điều chỉnh MVP dựa trên phản hồi khảo sát ban đầu (`v2.0 → v2.3`)
Từ phản hồi định tính ở khảo sát ban đầu (`n = 21`: sinh viên ngại nhập tay, không thích thông báo rườm rà, muốn tách riêng chi cố định và nhập tiền dễ nhìn), nhóm đã liên tục cải tiến sản phẩm qua 4 phiên bản thực tế trên repo:
- **`v2.0-MVP` (`d12f8a1`):** Tách gọn giao diện người dùng còn 4 tab (`Tổng quan → Lịch sử → Nâng cấp → Cài đặt`), khởi tạo lịch sử trống hoàn toàn để người dùng mới không bị rối bởi dữ liệu mẫu, hoàn thiện khung Freemium 3 gói.
- **`v2.1-MVP` (`43844df`):** Bổ sung ô nhập tiền tự động thêm dấu chấm phân cách hàng nghìn (`1.500.000đ`), cho phép chọn **ngày nạp ngân sách (Refill)** thay vì cố định mùng 1, thêm mục **"Đã chi trước đó"** cho người tải app giữa tháng và đề xuất trích `10%` tiết kiệm.
- **`v2.2-MVP` (`3538ba9`):** Gộp gọn các khoản chi cố định (trọ, điện, nước, mạng) thành 1 thao tác nhập, tự động cộng thu nhập thêm phát sinh trong tháng, bổ sung cơ chế chuyển tiền dư / hỏi trừ dư nợ sang chu kỳ mới và cảnh báo dư nợ `>100%` trên Burn-rate.
- **`v2.3-MVP` (`1fcebde`):** Thêm **hộp thoại xác nhận ngày Refill** để không reset nhầm, cơ chế **giữ Streak 30 ngày mở khóa Plus miễn phí 7 ngày** (ẩn Streak trong thời gian dùng thử để tránh hiểu nhầm), và nút Xuất CSV hiển thị trực quan trạng thái khóa dẫn sang gói Pro.

> *Đối chiếu tương đồng giữa App Android (`SafeSpend.apk`) và Web Demo (`mvp-preview.html`):* Hai phiên bản đồng bộ ~95% logic và giao diện 4 tab; điểm khác duy nhất là APK thật có thêm màn Onboarding 2 bước (cấp 5 quyền), Widget màn hình chính thật, hộp thoại xác nhận "không thu tiền thật" ở tab Nâng cấp và cơ chế đọc thông báo OTT (người dùng máy thật cần bật thông báo đẩy của app ngân hàng).

#### b. Kết quả Kiểm chứng MVP thực địa (`n = 8` sinh viên độc lập)
Nhằm kiểm chứng tính khả dụng và giá trị thực tế của `SafeSpend.apk` / `mvp-preview.html`, nhóm đã gửi sản phẩm cho **`8` sinh viên độc lập** (không có thành viên nhóm) trải nghiệm trực tiếp và thu thập phản hồi qua **Google Form kiểm chứng MVP** (`https://forms.gle/QLikFDRz46Z4yjrYA`, thu thập từ `28/12/2026` đến `29/12/2026`):

| Mã | Giả thuyết cần kiểm chứng | Tiêu chí đạt dự kiến | Kết quả thực tế (`n = 8`) |
| :---: | :--- | :--- | :--- |
| **H1** | Thẻ nổi Pin ngày khi mở app ngân hàng giúp sinh viên nhận thức rõ giới hạn chi trong ngày mà không thấy phiền. | `≥ 70%` đánh giá hữu ích (`≥ 4/5`) và không che thao tác quét QR. | **ĐẠT** — Điểm hữu ích TB **`4,38 / 5`**, **`7/8` (`87,5%`)** chấm `≥ 4/5`. Thẻ nhắc nổi: **`6/8` (`75,0%`)** thấy gọn không che QR, `1/8` (`12,5%`) hơi vướng nhẹ nhưng chấp nhận được nhờ `[Chỉ xem số dư (10p)]`, `1/8` (`12,5%`) chưa thử thẻ nhắc, **`0/8` thấy gây phiền**. |
| **H2** | Sinh viên đồng ý cấp quyền `NotificationListenerService` khi được giải thích cơ chế xử lý 100% cục bộ & chặn OTP. | `≥ 60%` người dùng thử Android tự hoàn tất cấp quyền hoặc chọn nhập tay thay thế. | **ĐẠT** — **`5/5` (`100%`)** người dùng máy Android cài APK thật hoàn tất cấp quyền đọc thông báo cục bộ và thấy yên tâm (`62,5%` tổng mẫu); `3/8` (`37,5%`) dùng iOS nên trải nghiệm bản Web Demo. *(Lưu ý: 2 bạn chọn "Cả hai" ở câu kênh thử nhưng báo dùng iOS ở câu cấp quyền.)* |
| **H3** | Luồng Onboarding & 4 tab (`Tổng quan → Lịch sử → Nâng cấp → Cài đặt`) đủ trực quan để thiết lập xong ngân sách tháng trong `< 2 phút`. | `≥ 80%` người thử tự thiết lập xong chu kỳ Refill + chi cố định không cần hướng dẫn thêm. | **ĐẠT** — **`7/8` (`87,5%`)** hoàn tất trong `< 2 phút` (`5/8` dưới `1` phút, `2/8` từ `1–2` phút); `1/8` (`12,5%`) mất trên `2` phút và hơi bối rối. |
| **H4** | Cơ chế Streak 30 ngày mở Plus 7 ngày & mức giá Plus `15k/tháng` / Pro `99k` tạo động lực sử dụng dài hạn. | Ghi nhận mức độ quan tâm và ngưỡng giá thực tế sau khi tự tay trải nghiệm MVP. | **Tích cực / Cần tối ưu thêm** — **`6/8` (`75,0%`)** phản hồi tích cực (`4/8` thấy Streak & giá Plus/Pro hợp lý; `2/8` dùng Free là đủ nhưng thích Streak); **`2/8` (`25,0%`)** đánh giá giá còn hơi cao hoặc chưa đủ động lực nâng cấp. |

**Bảng phản hồi chi tiết từng người dùng thử MVP (`8` sinh viên độc lập — ẩn danh):**

| Mã SV | Đối tượng & Kênh test | Thiết lập (H3) | Hữu ích & Thẻ nhắc (H1) | Cấp quyền & Giá (H2, H4) | Phản hồi thực tế (Điểm thích nhất & Vướng mắc) |
| :---: | :--- | :--- | :--- | :--- | :--- |
| **SV-01** | SV năm 4 (nhà riêng) • Cả hai (APK & Web) | `< 1 phút` | `5/5` • Gọn gàng, không che QR | Đã cấp quyền thành công • Streak & giá hợp lý | *"Rõ ràng từ khâu thiết kế đến quá trình sử dụng, giúp ích rất nhiều cho việc quản lý chi tiêu."* • Vướng mắc: `Không (N/A)`. |
| **SV-02** | SV năm 1–2 tự lập • Web Demo 4 Tab | `1–2 phút` | `4/5` • Gọn gàng, không che QR | Dùng iOS / Web Demo • Dùng Free, thích Streak | *"Giao diện tốt, sử dụng dễ dàng."* • Vướng mắc: `Không`. |
| **SV-03** | SV năm 1–2 tự lập • Chọn Cả hai (test iOS/Web) | `> 2 phút` (hơi bối rối) | `5/5` • Chưa thử tính năng thẻ nhắc | Dùng iOS / Web Demo • Giá còn cao / chưa đủ động lực | *"Giá rẻ."* • Vướng mắc: `Không có`. |
| **SV-04** | SV năm 3–4 tự lập • Cả hai (APK & Web) | `< 1 phút` | `5/5` • Gọn gàng, không che QR | Đã cấp quyền thành công • Streak & giá hợp lý | *"Giao diện cực kỳ trực quan, dễ làm quen và thao tác nhập liệu rất nhanh (chỉ mất vài giây ghi khoản chi, hợp thói quen chi lặt vặt của sinh viên)."* • Vướng mắc: `Không có`. |
| **SV-05** | SV ở cùng gia đình • APK thật (`SafeSpend.apk`) | `< 1 phút` | `3/5` • Gọn gàng, không che QR | Đã cấp quyền thành công • Streak & giá hợp lý | Không ghi góp ý chi tiết thêm. |
| **SV-06** | SV năm 1–2 tự lập • APK thật (`SafeSpend.apk`) | `1–2 phút` | `4/5` • Gọn gàng, không che QR | Đã cấp quyền thành công • Streak & giá hợp lý | *"Giao diện dễ sử dụng."* • Vướng mắc: `Chưa thấy vướng mắc đáng kể`. |
| **SV-07** | SV năm 3–4 tự lập • Cả hai (APK & Web) | `< 1 phút` | `5/5` • Gọn gàng, không che QR | Đã cấp quyền thành công • Giá còn cao / chưa đủ động lực | *"Mê."* • Vướng mắc: `Không`. |
| **SV-08** | SV năm 3–4 tự lập • Chọn Cả hai (test iOS/Web) | `< 1 phút` | `4/5` • Hơi vướng nhẹ nhưng ổn nhờ `[Chỉ xem số dư (10p)]` | Dùng iOS / Web Demo • Dùng Free, thích Streak | *"Có thói quen kiểm tra số dư thường xuyên hơn."* • Vướng mắc: `Không có`. |

**Bài học rút ra (Validated Learning) & Hướng điều chỉnh sản phẩm sau kiểm chứng:**
1. **Nhu cầu đa nền tảng iOS (`37,5%` người test dùng iOS):** Hiện MVP mới có file `.apk` cho Android khiến người dùng iOS phải trải nghiệm qua Web Demo; nhóm xác định ưu tiên mở rộng phiên bản iOS/PWA trong giai đoạn phát triển tiếp theo.
2. **Tối ưu hướng dẫn lần đầu (`SV-03` mất `>2 phút` & chưa thử thẻ nhắc):** Cần bổ sung tooltip hướng dẫn nhanh 1 chạm ngay khi mở tab `Tổng quan` và `Cài đặt` để người dùng mới dễ tìm thấy nút thử thẻ nhắc và thiết lập chu kỳ Refill nhanh hơn.
3. **Tăng giá trị chuyển đổi gói trả phí (`25,0%` chưa đủ động lực lên Plus/Pro):** Cần bổ sung thêm tính năng giá trị cao cho gói Plus/Pro (như biểu đồ phân tích chi tiêu cuối tháng theo danh mục, gói ưu đãi theo học kỳ) để thuyết phục sinh viên nâng cấp ngoài bản Free `0đ`.

---

## 7. Tài liệu tham khảo

### Sách & Giáo trình
1. Eric Ries (2012). *Khởi nghiệp tinh gọn (The Lean Startup)*. Nhà xuất bản Thời đại.
2. Nguyễn Đặng Tuấn Minh (2007). *Khởi nghiệp đổi mới sáng tạo - Tư duy và công cụ*. Nhà xuất bản Phụ nữ.
3. Nhóm chuyên môn ĐMST&KN (2025). *Bài giảng Học phần Đổi mới sáng tạo và khởi nghiệp (CH2021)*. Đại học Bách khoa Hà Nội.

### Website, Báo cáo thị trường & Nguồn tham khảo
4. Báo Nhân Dân (19/11/2025). *Đẩy nhanh sử dụng mã QR thanh toán*. Báo Nhân Dân. https://nhandan.vn/day-nhanh-su-dung-ma-qr-thanh-toan-post924223.html
5. Tin nhanh Chứng khoán / Đầu tư (24/11/2025). *10 tháng đầu năm 2025, giao dịch qua mã VietQR tăng mạnh so với cùng kỳ năm 2024*. Tin nhanh Chứng khoán. https://www.tinnhanhchungkhoan.vn/10-thang-dau-nam-2025-giao-dich-qua-ma-vietqr-tang-manh-so-voi-cung-ky-nam-2024-post380979.html
6. Báo Kinh tế & Dự báo / Công Thương (20/11/2025). *Thanh toán QR Code: Bước đột phá thúc đẩy kinh tế số Việt Nam*. Công Thương. https://kinhte.congthuong.vn/thanh-toan-qr-code-buoc-dot-pha-thuc-day-kinh-te-so-viet-nam-431271.html
7. Báo Tuổi Trẻ (05/09/2024). *Toàn cảnh giáo dục Việt Nam năm học 2024-2025*. Tuổi Trẻ Online. https://tuoitre.vn/toan-canh-giao-duc-viet-nam-nam-hoc-2024-2025-2024090510153954.htm
8. Báo Tuổi Trẻ (26/09/2025). *Gen Z: Mới hơn giữa tháng đã sạch tiền tiêu!*. Tuổi Trẻ Online. https://tuoitre.vn/moi-hon-giua-thang-da-sach-tien-tieu-20250926094343485.htm

---

## 8. Khảo sát khách hàng

### 8.1 Bộ 16 câu hỏi khảo sát thực tế (Google Form)
1. **Câu 1:** Bạn hiện là sinh viên năm mấy và đang sinh sống tại đâu?
2. **Câu 2:** Tổng ngân sách sinh hoạt hằng tháng của bạn (trợ cấp gia đình + thu nhập làm thêm, không tính học phí) là bao nhiêu?
3. **Câu 3:** Nguồn tiền sinh hoạt chính của bạn đến từ đâu và nhận theo chu kỳ nào?
4. **Câu 4 (Mở):** Hãy mô tả ngắn gọn một tháng điển hình từ lúc bạn nhận tiền trợ cấp/lương đến khi chi trả các khoản cố định (tiền trọ, điện nước, mạng) và sinh hoạt hằng ngày diễn ra như thế nào?
5. **Câu 5:** Phương thức thanh toán hằng ngày chủ yếu của bạn là gì? *(Chọn nhiều đáp án)*
6. **Câu 6:** Tần suất bạn rơi vào tình trạng đầu tháng chi tiêu thoải mái, tuần cuối tháng thiếu hụt tiền sinh hoạt là bao nhiêu?
7. **Câu 7:** Khi rơi vào cảnh thiếu tiền vào tuần cuối tháng, bạn thường gặp hậu quả hoặc xử lý theo cách nào? *(Chọn nhiều đáp án)*
8. **Câu 8 (Mở):** Hãy kể lại chi tiết LẦN GẦN NHẤT bạn bị hụt tiền hoặc phải thắt chặt chi tiêu vào cuối tháng: Nguyên nhân từ đâu và lúc đó bạn cảm thấy thế nào?
9. **Câu 9:** Hiện tại bạn đang kiểm soát chi tiêu hằng ngày bằng cách nào?
10. **Câu 10 (Mở):** Với cách quản lý tiền hoặc ứng dụng bạn đang/đã từng dùng: Tại sao bạn chọn cách đó (tham khảo từ ai), mất bao nhiêu thời gian mỗi ngày, và điều bất tiện nhất khiến bạn nản hoặc từ bỏ là gì?
11. **Câu 11 (Mở):** Khi sử dụng các ứng dụng ngân hàng hoặc quản lý tài chính, trải nghiệm hoặc thông báo nào (cảnh báo đỏ trách móc, nhập tay rườm rà, lo ngại bảo mật...) khiến bạn khó chịu hoặc e ngại nhất? Vì sao?
12. **Câu 12 (Mở):** Theo bạn, một giải pháp quản lý chi tiêu tối ưu dành riêng cho sinh viên cần hoạt động như thế nào để bạn duy trì sử dụng hằng ngày mà không thấy phiền phức?
13. **Câu 13:** Bạn có sẵn lòng cấp quyền cho ứng dụng đọc thông báo biến động số dư ngân hàng (chỉ xử lý cục bộ trên điện thoại, không thu thập mật khẩu hay mã OTP) để tự động tính định mức chi tiêu mỗi ngày không?
14. **Câu 14:** Bạn thường biết đến và quyết định tải các ứng dụng tiện ích mới qua kênh nào? *(Chọn nhiều đáp án)*
15. **Câu 15:** Nếu ứng dụng giúp bạn kiểm soát dòng tiền và tiết kiệm được ít nhất 300.000 - 500.000 VNĐ/tháng, bạn sẵn sàng sử dụng theo hình thức chi trả nào?
16. **Câu 16 (Mở):** Bạn có góp ý hoặc mong muốn bổ sung tính năng nào khác cho nhóm phát triển ứng dụng quản lý chi tiêu sinh viên không?

### 8.2 Tổng hợp kết quả khảo sát khách hàng thực tế (`n = 21`)

> *Nguồn:* Google Form khảo sát của **Nhóm 5 Tỷ Phú Tương Lai** (`https://forms.gle/4bzTLJbpKd2ddiGg8`, thu thập ngày `15/12/2026 – 19/12/2026`; dữ liệu được tổng hợp trên **`n = 21` khách hàng độc lập hợp lệ** sau khi loại trừ 2 phiếu từ thành viên nhóm để bảo đảm khách quan, ẩn danh hoàn toàn thông tin cá nhân).

| Nhóm chỉ số | Kết quả khảo sát thực tế (`n = 21`) |
| :--- | :--- |
| **Nơi sinh sống & hình thức ở (Câu 1)** | **`85,7%` (`18/21`)** học tại Hà Nội (**`38,1%` (`8/21`)** thuê trọ/KTX tự lập — gồm `19,0%` năm 1–2 và `19,0%` năm 3–4; **`47,6%` (`10/21`)** ở cùng gia đình tại HN); **`14,3%` (`3/21`)** tại tỉnh/TP khác. |
| **Ngân sách sinh hoạt / tháng (Câu 2)** | **`38,1%` (`8/21`)** dưới `2 triệu`; **`23,8%` (`5/21`)** từ `2–3,5 triệu`; **`14,3%` (`3/21`)** từ `3,5–5 triệu`; **`23,8%` (`5/21`)** trên `5 triệu` (gồm 1 trường hợp `10 triệu`). |
| **Nguồn tiền & chu kỳ nhận (Câu 3)** | **`33,3%` (`7/21`)** gia đình chu cấp 100% nhận 1 lần đầu tháng; **`28,6%` (`6/21`)** gia đình chia nhỏ theo tuần/không cố định; **`28,6%` (`6/21`)** gia đình một phần + làm thêm; **`4,8%` (`1/21`)** tự trang trải; **`4,8%` (`1/21`)** hết tiền mới xin. |
| **Thanh toán không tiền mặt (Câu 5)** | **`95,2%` (`20/21`)** dùng thanh toán không tiền mặt (**`85,7%` (`18/21`)** chuyển khoản/VietQR ngân hàng; **`61,9%` (`13/21`)** ví điện tử; `57,1%` (`12/21`) có dùng tiền mặt kèm theo; chỉ **`4,8%` (`1/21`)** thuần tiền mặt). |
| **Tần suất hụt tiền cuối tháng (Câu 6)** | **`76,2%` (`16/21`)** từng hụt tiền: **`19,0%` (`4/21`)** hầu như tháng nào cũng gặp (`≥8 th/năm`); **`14,3%` (`3/21`)** khá thường xuyên (`4–7 th/năm`); **`42,9%` (`9/21`)** thỉnh thoảng (`1–3 th/năm`); **`23,8%` (`5/21`)** chưa bao giờ gặp. |
| **Hậu quả khi thiếu tiền (Câu 7)** | **`42,9%` (`9/21`)** cắt giảm tối đa bữa ăn/chi tiêu (ăn mì gói, nhịn sáng); **`33,3%` (`7/21`)** xin ứng trước bố mẹ; **`14,3%` (`3/21`)** vay bạn bè/ví trả sau; **`9,5%` (`2/21`)** khất nợ tiền trọ/điện nước/nhóm; `47,6%` (`10/21`) chọn chưa từng gặp. |
| **Cách kiểm soát hiện tại (Câu 9)** | **`61,9%` (`13/21`)** không ghi chép gì (chỉ xem số dư app bank); **`23,8%` (`5/21`)** ghi thủ công (Notes/Excel/Sheets); **`14,3%` (`3/21`)** dùng app chuyên dụng (Spendee, MISA...). |
| **Mức độ đồng ý đọc TB cục bộ (Câu 13)** | **`57,1%` (`12/21`)** đồng ý: **`28,6%` (`6/21`)** nếu chỉ xử lý cục bộ không OTP/mật khẩu + **`28,6%` (`6/21`)** nếu có xác thực uy tín; **`14,3%` (`3/21`)** chỉ dùng nếu cho nhập số dư thủ công; **`28,6%` (`6/21`)** không đồng ý. |
| **Kênh biết đến & tải app (Câu 14)** | **`57,1%` (`12/21`)** video ngắn TikTok/Reels/Shorts; **`38,1%` (`8/21`)** hội nhóm/confession ĐH; **`33,3%` (`7/21`)** bạn bè giới thiệu trực tiếp; **`28,6%` (`6/21`)** tự tìm trên Store; `4,8%` (`1/21`) hỏi AI. |
| **Mức sẵn sàng chi trả — WTP (Câu 15)** | **`71,4%` (`15/21`)** chọn Free (**`61,9%` (`13/21`)** bản miễn phí + **`9,5%` (`2/21`)** không trả phí); **`9,5%` (`2/21`)** chọn gói tháng (`15k–25k/tháng`, Plus); **`19,0%` (`4/21`)** chọn gói trọn đời (`59k–99k/lần`, Pro). **Tổng WTP cân nhắc trả phí: `28,6%` (`6/21`).** |

**Tổng hợp Insight từ các câu hỏi mở (Câu 4, 8, 10, 11, 12, 16):**
- **Điểm đau thực tế:** Quét mã VietQR/chi nhiều khoản nhỏ (cà phê `5 lần/tuần`, mua đồ online, quà tặng) dễ làm lẹm vào tiền ăn cuối tháng; đầu tháng tiền điện nước tăng hoặc mua đồ đắt dẫn đến cuối tháng căng thẳng (`KH-05`, `KH-09`, `KH-12`, `KH-15`, `KH-19`).
- **Lý do bỏ app cũ:** Thao tác nhập tay tốn `5–10 phút/ngày`, bận học nên hay quên (`KH-17`, `KH-18`, `KH-19`); lo ngại bảo mật, ngại nhập mật khẩu và cảm thấy các app hiện nay hướng dẫn rườm rà (`KH-01`, `KH-03`, `KH-14`, `KH-16`, `KH-19`).
- **Kỳ vọng giải pháp:** Tự động tách khoản cố định, chia hạn mức an toàn theo ngày, nhắc nhẹ ngay khi chi/thanh toán, có biểu đồ tổng hợp đầu vào–đầu ra cuối tháng và giữ giao diện nhẹ, dễ thao tác (`KH-01`, `KH-03`, `KH-06`, `KH-07`, `KH-09`, `KH-12`, `KH-17`, `KH-18`).
- **Chiến lược không quảng cáo so với khảo sát WTP:** Dù `61,9%` (`13/21`) sẵn sàng dùng bản miễn phí có quảng cáo/voucher, SafeSpend chủ động loại bỏ hoàn toàn quảng cáo in-app để đáp ứng kỳ vọng giao diện nhẹ, không làm phiền (`KH-12`, `KH-18`, `KH-19`) và tạo lợi thế giữ chân người dùng trước khi chuyển đổi tự nhiên sang Plus/Pro.

### 8.3 Phụ lục: Bảng kết quả khảo sát chi tiết (`21` khách hàng độc lập — ẩn danh)

> *Lưu ý:* Toàn bộ họ tên và email của người tham gia khảo sát đã được ẩn danh thành mã `KH-01` – `KH-21` theo nguyên tắc bảo mật dữ liệu (đã loại trừ 2 phiếu từ thành viên nhóm); nội dung câu trả lời được giữ nguyên trung thực từ Google Form gốc.

| Mã KH | Đối tượng & Ngân sách (Câu 1–2) | Thanh toán & Tần suất hụt tiền (Câu 5–6) | Cách QL hiện tại & Vướng mắc (Câu 8–11) | Giải pháp kỳ vọng & Góp ý (Câu 12, 16) | Cấp quyền TB & WTP (Câu 13, 15) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **KH-01** | SV năm 1–2 tự lập HN • `10.000.000đ` | VietQR/CK • Hầu như tháng nào cũng hụt | Không ghi chép (xem app bank). Hụt tiền do việc đột xuất phải vay người thân; app hiện nay hướng dẫn phức tạp. | Cần thông báo ngay sau khi thanh toán & bảng tổng kết cuối tháng. | Không đồng ý • Free (quảng cáo/voucher) |
| **KH-02** | Ở cùng GĐ HN • `<2.000.000đ` | VietQR/CK, Ví ĐT, Tiền mặt • Chưa từng hụt | Ghi thủ công (5'/ngày, tham khảo Facebook) để biết chi nhiều vào đâu; chưa dùng app. | Chưa có ý kiến thêm. | Chỉ nhập số dư thủ công • Free |
| **KH-03** | Tỉnh/TP khác • `2–3,5 triệu` | VietQR/CK, Ví ĐT • Chưa từng hụt | Ghi thủ công (5p chia quỹ khi có lương). Từng hụt do đi viện; lo ngại bảo mật khi dùng app. | Tự động chia số dư theo định mức và nhắc khi tiêu quá hạn mức. | Đồng ý (cục bộ, không OTP) • Free |
| **KH-04** | Ở cùng GĐ HN • `<2.000.000đ` | Tiền mặt • Hầu như tháng nào cũng hụt | Không ghi chép (lười, nghĩ ít tiền không cần quản lý). Từng thiếu 10k trà đá phải vay bạn. | Hỏi điểm khác biệt của app so với các app quản lý hiện có. | Đồng ý (cục bộ, không OTP) • Free |
| **KH-05** | Ở cùng GĐ HN • `3,5–5 triệu` | VietQR/CK, Ví ĐT, Tiền mặt • Khá thường xuyên (`4–7 th/năm`) | Không ghi chép, chỉ trích tiền mặt/tiết kiệm. Hụt do chi quá tay dịp sinh nhật, mua quà. | Mong muốn tách quỹ riêng biệt. | Chỉ nhập số dư thủ công • Free |
| **KH-06** | SV năm 3–4 tự lập HN • `>5.000.000đ` | VietQR/CK, Tiền mặt • Chưa từng hụt | Không ghi chép (biết cần tiêu gì, dư 4–5 tr/tháng mua vàng). Ngại app bank lỗi sinh trắc học khi trời mưa. | Luôn có kế hoạch dự toán; app cần giao diện dễ thao tác, ưa nhìn, rõ mục. | Không đồng ý • Free |
| **KH-07** | Ở cùng GĐ HN • `<2.000.000đ` | VietQR/CK, Tiền mặt • Thỉnh thoảng (`1–3 th/năm`) | Không ghi chép. Từng phải ăn tiết kiệm hơn cuối tháng do phát sinh mua sắm, đi chơi, quà tặng. | Chia nhỏ số dư thành định mức an toàn mỗi ngày; vượt hạn mức ngày nào thì trừ vào các ngày khác. | Đồng ý (nếu có xác thực uy tín) • Free |
| **KH-08** | Tỉnh/TP khác • `<2.000.000đ` | VietQR/CK • Khá thường xuyên (`4–7 th/năm`) | Không ghi chép, chưa từng dùng app. Hụt tiền do tổ chức sinh nhật (từng phải ăn mì gói/cắt bữa). | Tách riêng từng phần tiền. | Đồng ý (nếu có xác thực uy tín) • **Pro trọn đời (59–99k)** |
| **KH-09** | SV năm 1–2 tự lập HN • `>5.000.000đ` | VietQR/CK, Ví ĐT • Thỉnh thoảng (`1–3 th/năm`) | Không ghi chép (chia 2 app bank + MoMo). Hay ra cafe ôn thi 5 lần/tuần nên lẹm vào tiền ăn; MB hay bảo trì. | Chia tiền sinh hoạt theo ngày và không tiêu lố ngân sách. | Đồng ý (cục bộ, không OTP) • Free |
| **KH-10** | Ở cùng GĐ HN • `>5.000.000đ` | VietQR/CK • Hầu như tháng nào cũng hụt | Không ghi chép; thấy app tài chính rườm rà và lười nhập. | Vứt vào tài khoản tiết kiệm. | Chỉ nhập số dư thủ công • Không trả phí |
| **KH-11** | SV năm 3–4 tự lập HN • `>5.000.000đ` | VietQR/CK, Ví ĐT • Thỉnh thoảng (`1–3 th/năm`) | Không ghi chép. Ngại nhất thông báo trừ tiền. | Chia nguồn tiền riêng ra các app khác nhau theo mục đích. | Không đồng ý • **Pro trọn đời (59–99k)** |
| **KH-12** | Ở cùng GĐ HN • `2–3,5 triệu` | Ví ĐT • Thỉnh thoảng (`1–3 th/năm`) | Ghi thủ công; ngại làm quen giao diện app. Từng lỡ deal 1,8 tr trên Shopee vì tiền kẹt trong tiết kiệm. | Giao diện nhẹ, đơn giản, không quảng cáo; mong tích hợp AI tự động hóa. | Đồng ý (nếu có xác thực uy tín) • **Pro trọn đời (59–99k)** |
| **KH-13** | Ở cùng GĐ HN • `<2.000.000đ` | VietQR/CK, Tiền mặt • Thỉnh thoảng (`1–3 th/năm`) | Không ghi chép (đã có kế hoạch sẵn). Từng phải khất nợ nhóm khi thiếu nhẹ cuối tháng. | Cần tập trung cá nhân hóa cho từng đối tượng khách hàng. | Đồng ý (nếu có xác thực uy tín) • Free |
| **KH-14** | Ở cùng GĐ HN • `3,5–5 triệu` | VietQR/CK, Ví ĐT • Chưa từng hụt | Không ghi chép (để tiền vào MoMo cho đỡ tiêu). Hết tiền vì bao người yêu ăn; ngại nhập lại mật khẩu. | Để hết tiền vào ví riêng, không nhìn thấy sẽ đỡ tiêu; đề xuất vui thêm thử thách mới cho rút tiền. | Không đồng ý • Free |
| **KH-15** | SV năm 3–4 tự lập HN • `2–3,5 triệu` | VietQR/CK, Ví ĐT, Tiền mặt • Hầu như tháng nào cũng hụt | Dùng app (Spendee/MISA), tham khảo người thân. Hụt do quét khoản to không dư; ngại thao tác. | Muốn app đơn giản, dễ dùng (cũng hay cắt bữa/vay tạm khi hụt). | Đồng ý (cục bộ, không OTP) • **Plus/Pro tháng (15–25k)** |
| **KH-16** | Ở cùng GĐ HN • `<2.000.000đ` | VietQR/CK, Tiền mặt • Thỉnh thoảng (`1–3 th/năm`) | Không ghi chép. Nhận học bổng xong tiêu quá tay gần Tết phải đợi 2 tuần; lo ngại bảo mật. | Nhắc định mức chi tiêu hàng tuần. | Đồng ý (nếu có xác thực uy tín) • Free |
| **KH-17** | SV năm 1–2 tự lập HN • `2–3,5 triệu` | VietQR/CK, Ví ĐT, Tiền mặt • Chưa từng hụt | Dùng app (Spendee/MISA), học từ YouTube, mất `5–10 phút/ngày`; hay quên vì phải nhập tay. | Dự trù, tách riêng một phần tiền trọ từ đầu tháng. | Đồng ý (nếu có xác thực uy tín) • **Pro trọn đời (59–99k)** |
| **KH-18** | Ở cùng GĐ HN • `<2.000.000đ` | VietQR/CK, Ví ĐT, Tiền mặt • Thỉnh thoảng (`1–3 th/năm`) | Ghi bằng Google Sheets tự thiết kế; chê app khác nhập tay rườm rà, ít tính năng. | Tự động chia số dư thành định mức an toàn mỗi ngày; mong quản lý cả đầu vào–đầu ra + biểu đồ tháng/năm + nhắc săn sale. | Đồng ý (cục bộ, không OTP) • Free |
| **KH-19** | SV năm 3–4 tự lập HN • `3,5–5 triệu` | VietQR/CK, Ví ĐT, Tiền mặt • Khá thường xuyên (`4–7 th/năm`) | Không ghi chép vì nhiều khoản nhỏ lẻ ghi rất tốn thời gian. Đầu tháng tiền điện nước tăng + mua đồ đắt nên cuối tháng stress, mệt mỏi. | Tách riêng các quỹ tiền. | Không đồng ý • Free |
| **KH-20** | Tỉnh/TP khác • `<2.000.000đ` | VietQR/CK, Ví ĐT, Tiền mặt • Thỉnh thoảng (`1–3 th/năm`) | Ghi thủ công (Notes/bảng tính). | Gợi ý đổi tiền mặt để kiểm soát tiêu dùng. | Không đồng ý • **Plus/Pro tháng (15–25k)** |
| **KH-21** | SV năm 1–2 tự lập HN • `2–3,5 triệu` | Ví ĐT • Thỉnh thoảng (`1–3 th/năm`) | Dùng app (Spendee/MISA). Khó chịu khi app nhắc đóng tiền tiết kiệm. | Chia 2 phần: tiêu một nửa, tiết kiệm một nửa. | Đồng ý (cục bộ, không OTP) • Không trả phí |
