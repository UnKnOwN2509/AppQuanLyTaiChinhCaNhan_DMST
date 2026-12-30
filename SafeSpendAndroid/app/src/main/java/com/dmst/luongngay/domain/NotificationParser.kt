package com.dmst.luongngay.domain

import com.dmst.luongngay.model.BankAppConfig
import com.dmst.luongngay.model.TransactionRecord
import com.dmst.luongngay.model.TransactionType
import java.util.UUID
import kotlin.math.abs

sealed class ParseResult {
    data class ValidTransaction(val record: TransactionRecord) : ParseResult()
    data class FilteredNoise(val reason: String, val rawText: String) : ParseResult()
}

data class SimulatedNotification(
    val packageName: String,
    val title: String,
    val text: String,
    val expectedValid: Boolean
)

private data class BankMatchRule(
    val canonicalPackage: String,
    val packageAliases: Set<String>,
    val smsTitleRegex: Regex,
    val smsBodyPrefixRegex: Regex
)

object NotificationParser {

    const val DEDUP_WINDOW_MILLIS = 60_000L

    val defaultBankApps: List<BankAppConfig> = listOf(
        BankAppConfig("com.VCB", "Vietcombank", true),
        BankAppConfig("com.vietinbank.ipay", "VietinBank iPay", true),
        BankAppConfig("com.vnpay.bidv", "BIDV SmartBanking", true),
        BankAppConfig("vn.com.techcombank.bb.app", "Techcombank", true),
        BankAppConfig("com.mbmobile", "MB Bank", true),
        BankAppConfig("com.mservice.momotransfer", "MoMo", true)
    )

    // Danh sach goi ung dung Tin nhan SMS pho bien tren Android (khong can quyen READ_SMS)
    private val smsAppPackages: Set<String> = setOf(
        "com.google.android.apps.messaging",
        "com.android.mms",
        "com.android.messaging",
        "com.samsung.android.messaging",
        "com.vivo.message",
        "com.coloros.mms",
        "com.oplus.mms",
        "com.oneplus.mms",
        "com.miui.mms",
        "com.huawei.message",
        "com.hihonor.mms",
        "com.sonyericsson.conversations",
        "com.asus.message",
        "com.lge.message",
        "com.htc.sense.mms",
        "com.motorola.messaging"
    )

    private val genericSmsTitles: Set<String> = setOf(
        "tin nhắn", "tin nhan", "messages", "message", "sms", "mms"
    )

    private val bankMatchRules: List<BankMatchRule> = listOf(
        BankMatchRule(
            canonicalPackage = "com.VCB",
            packageAliases = setOf("com.vcb", "com.vcb.digibank"),
            smsTitleRegex = Regex("""vietcombank|\bvcb\b|vcb[\s-]?digibank""", RegexOption.IGNORE_CASE),
            smsBodyPrefixRegex = Regex("""vietcombank|vcb[\s-]?digibank""", RegexOption.IGNORE_CASE)
        ),
        BankMatchRule(
            canonicalPackage = "com.vietinbank.ipay",
            packageAliases = setOf("com.vietinbank.ipay"),
            smsTitleRegex = Regex("""vietinbank|\bipay\b|\bctg\b""", RegexOption.IGNORE_CASE),
            smsBodyPrefixRegex = Regex("""vietinbank|ipay""", RegexOption.IGNORE_CASE)
        ),
        BankMatchRule(
            canonicalPackage = "com.vnpay.bidv",
            packageAliases = setOf("com.vnpay.bidv"),
            smsTitleRegex = Regex("""\bbidv\b|smartbanking""", RegexOption.IGNORE_CASE),
            smsBodyPrefixRegex = Regex("""\bbidv\b|smartbanking""", RegexOption.IGNORE_CASE)
        ),
        BankMatchRule(
            canonicalPackage = "vn.com.techcombank.bb.app",
            packageAliases = setOf("vn.com.techcombank.bb.app", "vn.com.techcombank.bb.app.mobile"),
            smsTitleRegex = Regex("""techcombank|\btcb\b""", RegexOption.IGNORE_CASE),
            smsBodyPrefixRegex = Regex("""techcombank""", RegexOption.IGNORE_CASE)
        ),
        BankMatchRule(
            canonicalPackage = "com.mbmobile",
            packageAliases = setOf("com.mbmobile"),
            smsTitleRegex = Regex("""mbbank|mb[\s-]?bank|\bmb\b""", RegexOption.IGNORE_CASE),
            smsBodyPrefixRegex = Regex("""mbbank|mb[\s-]?bank""", RegexOption.IGNORE_CASE)
        ),
        BankMatchRule(
            canonicalPackage = "com.mservice.momotransfer",
            packageAliases = setOf("com.mservice.momotransfer", "com.mservice.momo"),
            smsTitleRegex = Regex("""\bmomo\b|ví\s*momo|vi\s*momo""", RegexOption.IGNORE_CASE),
            smsBodyPrefixRegex = Regex("""\bmomo\b|ví\s*momo|vi\s*momo""", RegexOption.IGNORE_CASE)
        )
    )

    // Tu khoa bao mat / he thong: chan tuyet doi trong moi truong hop
    private val hardNoiseKeywords = listOf(
        "otp", "mã xác thực", "ma xac thuc", "smartotp", "mật khẩu", "mat khau",
        "mã pin", "ma pin", "không chia sẻ", "khong chia se",
        "cài đặt ngay", "nhắc hẹn", "bảo trì", "bao tri", "đăng nhập", "dang nhap"
    )

    // Tu khoa quang cao: chi chan khi KHONG co cau truc giao dich hoan tat thuc te
    private val promoNoiseKeywords = listOf(
        "khuyến mãi", "khuyen mai", "ưu đãi", "uu dai", "voucher", "giảm giá",
        "giam gia", "quảng cáo", "quang cao", "flash sale", "trúng thưởng",
        "trung thuong", "hoàn xu", "tặng bạn", "tang ban", "mời bạn bè",
        "nhận quà", "nhan qua", "nhận voucher", "nhan voucher", "lên đến", "len den"
    )

    private val completedTransactionMarkers = listOf(
        "giao dịch", "giao dich", "gd:", "gd ",
        "biến động số dư", "bien dong so du", "số dư tk", "so du tk", "sd tk",
        "thay đổi", "thay doi",
        "thanh toán thành công", "thanh toan thanh cong",
        "chuyển khoản thành công", "chuyen khoan thanh cong",
        "chuyển tiền thành công", "chuyen tien thanh cong",
        "chuyển thành công", "chuyen thanh cong",
        "đã chuyển", "da chuyen", "vừa chuyển", "vua chuyen",
        "rút tiền thành công", "rut tien thanh cong", "đã rút", "da rut",
        "đã thanh toán", "da thanh toan", "vừa thanh toán", "vua thanh toan",
        "nhận tiền", "nhan tien", "nhận được", "nhan duoc",
        "đã nhận", "da nhan", "vừa nhận", "vua nhan",
        "chuyển cho bạn", "chuyen cho ban", "gửi cho bạn", "gui cho ban",
        "tiền về", "tien ve",
        "nạp tiền thành công", "nap tien thanh cong",
        "hoàn tiền thành công", "hoan tien thanh cong",
        "bị trừ", "bi tru", "trừ tiền", "tru tien", "cộng tiền", "cong tien"
    )

    // Uu tien bat chuoi co dau +/- ro rang kem so tien VND/VNĐ/đ/Đ (ho tro tu 3 chu so tro len)
    private val signedAmountRegex = Regex(
        """([+-])\s*(\d{1,3}(?:[.,]\d{3})+|\d{3,})\s*(?:đ|Đ|d|D|vnđ|VNĐ|vnd|VND)(?![\p{L}\p{N}])""",
        RegexOption.IGNORE_CASE
    )

    // Tang 2: cum tu dong tu giao dich kem so tien (ho tro tu dem nhu "thanh cong", "tien thanh cong")
    private val verbAmountRegex = Regex(
        """(?:số tiền(?:\s+(?:giao dịch|gd))?|so tien(?:\s+(?:giao dịch|gd))?|thanh toán(?:\s+thành công)?|thanh toan(?:\s+thanh cong)?|chuyển khoản(?:\s+thành công)?|chuyen khoan(?:\s+thanh cong)?|chuyển tiền(?:\s+thành công)?|chuyen tien(?:\s+thanh cong)?|chuyển thành công|chuyen thanh cong|chuyển cho bạn|chuyen cho ban|rút tiền(?:\s+thành công)?|rut tien(?:\s+thanh cong)?|rút|rut|nạp tiền(?:\s+điện thoại)?(?:\s+thành công)?|nap tien(?:\s+dien thoai)?(?:\s+thanh cong)?|nạp(?:\s+thành công)?|nap(?:\s+thanh cong)?|hoàn tiền(?:\s+thành công)?|hoan tien(?:\s+thanh cong)?|bị trừ|bi tru|trừ|tru|chi|chuyển|chuyen|nhận(?:\s+được|\s+tiền)?|nhan(?:\s+duoc|\s+tien)?|cộng|cong|giảm|giam|tăng|tang|thay đổi|thay doi|giao dịch|gd)[:\s]+([+-]?\s*(?:\d{1,3}(?:[.,]\d{3})+|\d{3,}))\s*(?:đ|Đ|d|D|vnđ|VNĐ|vnd|VND)(?![\p{L}\p{N}])""",
        RegexOption.IGNORE_CASE
    )

    // Tang 3 (du phong): chi chay khi da khop dau hieu giao dich hoan tat (bat mau co ten nguoi nhan xen giua)
    private val currencyAmountRegex = Regex(
        """([+-]?\s*(?:\d{1,3}(?:[.,]\d{3})+|\d{3,}))\s*(?:đ|Đ|d|D|vnđ|VNĐ|vnd|VND)(?![\p{L}\p{N}])""",
        RegexOption.IGNORE_CASE
    )

    private val strongIncomeHints = listOf(
        "nhận tiền", "nhan tien", "nhận được", "nhan duoc",
        "đã nhận", "da nhan", "vừa nhận", "vua nhan",
        "chuyển cho bạn", "chuyen cho ban", "gửi cho bạn", "gui cho ban",
        "chuyển đến bạn", "chuyen den ban",
        "tiền về", "tien ve", "cộng tiền", "cong tien",
        "được cộng", "duoc cong", "hoàn tiền", "hoan tien",
        "tăng ", "tang "
    )

    private val activeExpenseMarkers = listOf(
        "bạn đã chuyển", "ban da chuyen", "bạn vừa chuyển", "ban vua chuyen",
        "thanh toán", "thanh toan", "bị trừ", "bi tru",
        "đã rút", "da rut", "rút tiền", "rut tien",
        "nạp điện thoại", "nap dien thoai",
        "nạp tiền điện thoại", "nap tien dien thoai"
    )

    private val strongExpenseHints = listOf(
        "thanh toán", "thanh toan", "bị trừ", "bi tru",
        "trừ tiền", "tru tien", "đã trừ", "da tru",
        "rút tiền", "rut tien", "đã rút", "da rut",
        "nạp điện thoại", "nap dien thoai",
        "nạp tiền điện thoại", "nap tien dien thoai",
        "nạp data", "nap data", "nạp thẻ", "nap the",
        "quét qr", "quet qr", "giảm ", "giam ",
        "chuyển khoản", "chuyen khoan", "chuyển tiền", "chuyen tien",
        "đã chuyển", "da chuyen", "vừa chuyển", "vua chuyen",
        "chuyển thành công", "chuyen thanh cong"
    )

    private val generalExpenseHints = listOf(
        "-", "trừ", "tru ", "chi ", "chuyển", "chuyen", "mua"
    )

    private val generalIncomeHints = listOf(
        "+", "nhận", "nhan", "cộng", "cong", "trợ cấp"
    )

    // Loai bo phan so du theo sau boi chu so de tranh bat nham so du thanh so tien giao dich
    // Dong thoi GIU NGUYEN cum "SD TK 1029****88 -50,000 VND" va "So du TK VCB ... thay doi"
    private val trailingBalanceRegex = Regex(
        """(?<!biến động\s)(?<!bien dong\s)\b(?:số dư|so du|sd|balance)(?:\s+(?:hiện tại|hien tai|khả dụng|kha dung|cuối|cuoi|mới|moi|còn lại|con lai))?\s*[:=]?\s*(?=\d)[\d.,\s]+(?:đ|Đ|d|D|vnđ|VNĐ|vnd|VND)?(?![\p{L}\p{N}])""",
        RegexOption.IGNORE_CASE
    )

    fun isSmsPackage(packageName: String): Boolean {
        return packageName.lowercase() in smsAppPackages
    }

    fun isDuplicateTransaction(
        candidate: TransactionRecord,
        recentTransactions: List<TransactionRecord>,
        windowMillis: Long = DEDUP_WINDOW_MILLIS
    ): Boolean {
        return recentTransactions.any { existing ->
            existing.bankName.equals(candidate.bankName, ignoreCase = true) &&
                existing.type == candidate.type &&
                existing.amountVnd == candidate.amountVnd &&
                abs(candidate.timestampMillis - existing.timestampMillis) <= windowMillis
        }
    }

    private fun resolveBank(
        packageName: String,
        title: String,
        body: String,
        enabledBanks: List<BankAppConfig>
    ): BankAppConfig? {
        val activeBanks = enabledBanks.filter { it.enabled }
        val lowerPkg = packageName.lowercase()

        // Uu tien 1: khop goi ung dung OTT (khong phan biet hoa thuong & ho tro bi danh)
        activeBanks.firstOrNull { it.packageName.equals(packageName, ignoreCase = true) }
            ?.let { return it }

        val aliasRule = bankMatchRules.firstOrNull { lowerPkg in it.packageAliases }
        if (aliasRule != null) {
            activeBanks.firstOrNull {
                it.packageName.equals(aliasRule.canonicalPackage, ignoreCase = true)
            }?.let { return it }
        }

        // Uu tien 2: thong bao tu ung dung Tin nhan SMS -> khop Brandname trong tieu de (hoac dau body neu tieu de chung)
        if (isSmsPackage(packageName)) {
            val trimmedTitle = title.trim()
            if (trimmedTitle.isNotEmpty()) {
                val titleRule = bankMatchRules.firstOrNull { it.smsTitleRegex.containsMatchIn(trimmedTitle) }
                if (titleRule != null) {
                    activeBanks.firstOrNull {
                        it.packageName.equals(titleRule.canonicalPackage, ignoreCase = true)
                    }?.let { return it }
                }
            }

            if (trimmedTitle.isEmpty() || trimmedTitle.lowercase() in genericSmsTitles) {
                val bodyPrefix = body.trim().take(45)
                if (bodyPrefix.isNotEmpty()) {
                    val bodyRule = bankMatchRules.firstOrNull { it.smsBodyPrefixRegex.containsMatchIn(bodyPrefix) }
                    if (bodyRule != null) {
                        activeBanks.firstOrNull {
                            it.packageName.equals(bodyRule.canonicalPackage, ignoreCase = true)
                        }?.let { return it }
                    }
                }
            }
        }

        return null
    }

    fun parse(
        packageName: String,
        title: String,
        body: String,
        enabledBanks: List<BankAppConfig> = defaultBankApps
    ): ParseResult {
        val bank = resolveBank(packageName, title, body, enabledBanks)
            ?: return ParseResult.FilteredNoise(
                "Gói ứng dụng / người gửi SMS không nằm trong danh sách ngân hàng/ví hỗ trợ",
                "$title: $body"
            )

        val combined = "$title $body".trim()
        val lower = combined.lowercase()

        val matchedHardNoise = hardNoiseKeywords.firstOrNull { lower.contains(it) }
        if (matchedHardNoise != null) {
            return ParseResult.FilteredNoise("Chứa từ khóa bảo mật/hệ thống ($matchedHardNoise)", combined)
        }

        val beforeBalance = trailingBalanceRegex.replace(combined, " ").replace(Regex("""\s+"""), " ").trim()
            .ifBlank { combined }
        val lowerBeforeBalance = beforeBalance.lowercase()
        val signedMatch = signedAmountRegex.find(beforeBalance)
        val hasCompletedMarker = completedTransactionMarkers.any { lower.contains(it) }

        val matchedPromoNoise = promoNoiseKeywords.firstOrNull { lower.contains(it) }
        if (matchedPromoNoise != null && signedMatch == null && !hasCompletedMarker) {
            return ParseResult.FilteredNoise("Chứa từ khóa khuyến mãi ($matchedPromoNoise)", combined)
        }

        val amountVnd: Long?
        val type: TransactionType?

        if (signedMatch != null) {
            val sign = signedMatch.groupValues[1]
            amountVnd = normalizeAmount(signedMatch.groupValues[2])
            type = if (sign == "+") TransactionType.INCOME else TransactionType.EXPENSE
        } else {
            val verbMatch = verbAmountRegex.find(beforeBalance)
            if (verbMatch != null) {
                val rawAmount = verbMatch.groupValues[1].trim()
                amountVnd = normalizeAmount(rawAmount)
                type = when {
                    rawAmount.startsWith("-") -> TransactionType.EXPENSE
                    rawAmount.startsWith("+") -> TransactionType.INCOME
                    else -> inferType(lowerBeforeBalance)
                }
            } else if (hasCompletedMarker) {
                val fallbackMatch = currencyAmountRegex.find(beforeBalance)
                if (fallbackMatch != null) {
                    val rawAmount = fallbackMatch.groupValues[1].trim()
                    amountVnd = normalizeAmount(rawAmount)
                    type = when {
                        rawAmount.startsWith("-") -> TransactionType.EXPENSE
                        rawAmount.startsWith("+") -> TransactionType.INCOME
                        else -> inferType(lowerBeforeBalance)
                    }
                } else {
                    amountVnd = null
                    type = null
                }
            } else {
                amountVnd = null
                type = null
            }
        }

        if (amountVnd == null || amountVnd <= 0L || type == null) {
            return ParseResult.FilteredNoise("Không khớp định dạng giao dịch (+/- tiền VND)", combined)
        }

        val sanitizedNote = sanitizePreview(beforeBalance)
        return ParseResult.ValidTransaction(
            TransactionRecord(
                id = UUID.randomUUID().toString(),
                bankName = bank.displayName,
                packageName = packageName,
                type = type,
                amountVnd = amountVnd,
                note = sanitizedNote
            )
        )
    }

    private fun normalizeAmount(rawDigits: String): Long? {
        val clean = rawDigits
            .replace("+", "")
            .replace("-", "")
            .replace(".", "")
            .replace(",", "")
            .replace(" ", "")
        return clean.toLongOrNull()
    }

    private fun inferType(lowerText: String): TransactionType? {
        val isTopUpWallet = (lowerText.contains("nạp") || lowerText.contains("nap")) &&
            (lowerText.contains("vào ví") || lowerText.contains("vao vi"))
        val isStrongIncome = strongIncomeHints.any { lowerText.contains(it) } || isTopUpWallet
        val hasActiveExpense = activeExpenseMarkers.any { lowerText.contains(it) }
        val isStrongExpense = strongExpenseHints.any { lowerText.contains(it) }

        return when {
            isStrongIncome && !hasActiveExpense -> TransactionType.INCOME
            isStrongExpense -> TransactionType.EXPENSE
            generalExpenseHints.any { lowerText.contains(it) } -> TransactionType.EXPENSE
            generalIncomeHints.any { lowerText.contains(it) } -> TransactionType.INCOME
            else -> null
        }
    }

    private fun sanitizePreview(text: String): String {
        return text.replace(Regex("""\b\d{9,16}\b"""), "****")
            .take(90)
            .trim()
    }

    /**
     * 20 mau thong bao gia lap kiem thu bo loc giao dich & chan nhieu:
     * - 10 giao dich +/- tien that tu Vietcombank, VietinBank iPay, BIDV, Techcombank, MB Bank, MoMo
     * - 10 tin nhieu (OTP, khuyen mai, quang cao, tin nhan ca nhan)
     */
    fun buildTwentyTestNotifications(): List<SimulatedNotification> = listOf(
        // 10 giao dich that
        SimulatedNotification("com.mbmobile", "MB Bank", "TK 0987****12 GD: -35.000 VND luc 12:15. Com rang BKA. So du: 2.410.000 VND", true),
        SimulatedNotification("com.VCB", "Vietcombank", "SD TK 1029****88 -25.000 VND luc 08:10 Tra da & banh mi. SD: 1.850.000 VND", true),
        SimulatedNotification("com.mservice.momotransfer", "MoMo", "Thanh toán thành công -45.000đ tại Highlands Coffee Bách Khoa.", true),
        SimulatedNotification("com.vnpay.bidv", "BIDV", "TK 2151****09 GD: -18.000 VND gui xe & in tai lieu. So du: 920.000 VND", true),
        SimulatedNotification("vn.com.techcombank.bb.app", "Techcombank", "Biến động số dư: -60.000 VND. Thanh toán QR Bun Dau Mam Tom.", true),
        SimulatedNotification("com.vietinbank.ipay", "VietinBank iPay", "TK 1088****22 -22.000 VND Mua do dung hoc tap. So du: 1.120.000 VND", true),
        SimulatedNotification("com.mbmobile", "MB Bank", "TK 0987****12 GD: +4.500.000 VND Bo me chuyen tro cap thang moi.", true),
        SimulatedNotification("com.mservice.momotransfer", "MoMo", "Nhận tiền: +50.000đ từ Minh Anh (trả tiền trà sữa hôm qua).", true),
        SimulatedNotification("com.VCB", "Vietcombank", "SD TK 1029****88 -30.000 VND Thanh toan QR Quan Com Binh Dan.", true),
        SimulatedNotification("com.vietinbank.ipay", "VietinBank iPay", "Giao dịch -15.000đ thanh toán vé xe buýt tháng.", true),

        // 10 tin nhieu can loai bo 100%
        SimulatedNotification("com.mbmobile", "MB Bank", "Mã OTP xác thực giao dịch của Quý khách là 482910. Không chia sẻ cho ai.", false),
        SimulatedNotification("com.mservice.momotransfer", "MoMo", "Ưu đãi HOT! Nhận voucher giảm giá 50.000đ khi đặt đồ ăn trưa nay!", false),
        SimulatedNotification("com.VCB", "Vietcombank", "SmartOTP: Mật khẩu dùng một lần cho giao dịch chuyển khoản: 991204.", false),
        SimulatedNotification("vn.com.techcombank.bb.app", "Techcombank", "Khuyến mãi hoàn xu tới 200.000đ khi mở thẻ tín dụng sinh viên.", false),
        SimulatedNotification("com.vnpay.bidv", "BIDV", "Thông báo bảo trì hệ thống từ 01:00 đến 02:00 sáng Chủ nhật.", false),
        SimulatedNotification("com.facebook.orca", "Messenger", "Bạn cùng phòng: Tối nay ăn lẩu 150.000đ nhé, nhớ mang ví!", false),
        SimulatedNotification("com.shopee.vn", "Shopee", "Flash Sale 12.12! Săn deal 1.000đ chỉ trong khung giờ vàng!", false),
        SimulatedNotification("com.vietinbank.ipay", "VietinBank iPay", "Cảnh báo đăng nhập trên thiết bị mới lúc 21:05.", false),
        SimulatedNotification("com.mservice.momotransfer", "MoMo", "Mời bạn bè dùng MoMo để nhận quà tặng bạn lên đến 500.000đ!", false),
        SimulatedNotification("com.google.android.gm", "Gmail", "Hóa đơn tiền điện ký túc xá tháng này là 180.000đ.", false)
    )
}
