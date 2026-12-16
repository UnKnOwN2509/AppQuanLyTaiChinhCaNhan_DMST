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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.dmst.luongngay.data.AppUiState
import com.dmst.luongngay.domain.BudgetCalculator
import com.dmst.luongngay.model.TransactionRecord
import com.dmst.luongngay.model.TransactionStatus
import com.dmst.luongngay.model.TransactionType
import com.dmst.luongngay.ui.theme.PrimaryBlue
import com.dmst.luongngay.ui.theme.SafeGreen
import com.dmst.luongngay.ui.theme.SoftAlertOrange
import com.dmst.luongngay.ui.theme.TextDark
import com.dmst.luongngay.ui.theme.TextMuted
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    uiState: AppUiState,
    onAddManualTransaction: (TransactionType, Long, String, Boolean) -> Unit,
    onSettlePendingSplit: (String, Boolean) -> Unit,
    onExportCsv: () -> Unit,
    onNavigateToUpgrade: () -> Unit
) {
    var selectedFilter by remember { mutableIntStateOf(0) } // 0: Tat ca, 1: Chi, 2: Thu, 3: Tra ho
    var showAddDialog by remember { mutableStateOf(false) }

    val isPlusOrPro = uiState.budgetState.subscriptionTier.hasPlusFeatures
    val isPro = uiState.budgetState.subscriptionTier.hasProFeatures

    val totalIncome = uiState.transactions
        .filter { it.type == TransactionType.INCOME }
        .sumOf { it.amountVnd }
    val totalPersonalExpense = uiState.transactions
        .filter { it.type == TransactionType.EXPENSE && it.status == TransactionStatus.PERSONAL }
        .sumOf { it.amountVnd }
    val pendingSplits = uiState.transactions.filter { it.status == TransactionStatus.PENDING_SPLIT }
    val pendingTotal = pendingSplits.sumOf { it.amountVnd }

    val filteredTransactions = when (selectedFilter) {
        1 -> uiState.transactions.filter { it.type == TransactionType.EXPENSE }
        2 -> uiState.transactions.filter { it.type == TransactionType.INCOME }
        3 -> uiState.transactions.filter { it.status == TransactionStatus.PENDING_SPLIT || it.status == TransactionStatus.SETTLED_SPLIT }
        else -> uiState.transactions
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Tom tat thu chi & nut hanh dong
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Biến động thu chi cục bộ",
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SummaryPill(
                            label = "Tổng thu",
                            value = "+${BudgetCalculator.formatVnd(totalIncome)}",
                            color = SafeGreen,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryPill(
                            label = "Chi cá nhân",
                            value = "-${BudgetCalculator.formatVnd(totalPersonalExpense)}",
                            color = TextDark,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryPill(
                            label = "Trả hộ 24h",
                            value = BudgetCalculator.formatVnd(pendingTotal),
                            color = PrimaryBlue,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { showAddDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Ghi thu / chi", style = MaterialTheme.typography.labelMedium)
                        }
                        OutlinedButton(
                            onClick = { if (isPro) onExportCsv() else onNavigateToUpgrade() },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (isPro) Icons.Default.Download else Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (isPro) PrimaryBlue else TextMuted,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isPro) "Xuất CSV" else "Xuất CSV (Pro)",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isPro) PrimaryBlue else TextMuted
                            )
                        }
                    }
                }
            }
        }

        // Bo loc chip
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Tất cả", "Chi tiêu", "Thu nhập", "Trả hộ").forEachIndexed { idx, label ->
                    val selected = selectedFilter == idx
                    if (selected) {
                        Button(
                            onClick = { selectedFilter = idx },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(label, style = MaterialTheme.typography.labelSmall)
                        }
                    } else {
                        OutlinedButton(
                            onClick = { selectedFilter = idx },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(label, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        // Khoan cho hoan tien (Plus / Pro)
        if (pendingSplits.isNotEmpty()) {
            item {
                Text(
                    text = "Đang tạm treo (Trả hộ / Chia tiền 24h)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            }
            items(pendingSplits, key = { "split_${it.id}" }) { splitTx ->
                val isExpired = splitTx.splitExpiresAtMillis != null &&
                    splitTx.splitExpiresAtMillis <= System.currentTimeMillis()
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF2FF))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${splitTx.bankName} • ${BudgetCalculator.formatVnd(splitTx.amountVnd)}",
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E3A8A)
                            )
                            Text(
                                text = if (isExpired) "Quá 24h • Xác nhận ngay" else "Chưa trừ định mức",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isExpired) FontWeight.Bold else FontWeight.Normal,
                                color = if (isExpired) SoftAlertOrange else PrimaryBlue
                            )
                        }
                        Text(
                            text = splitTx.note,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF3730A3)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onSettlePendingSplit(splitTx.id, true) },
                                colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Bạn đã trả lại", style = MaterialTheme.typography.labelMedium)
                            }
                            OutlinedButton(
                                onClick = { onSettlePendingSplit(splitTx.id, false) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Tính chi cá nhân", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }

        // Danh sach giao dich hoac trang thai trong
        if (filteredTransactions.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = TextMuted,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = "Chưa có giao dịch nào",
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        Text(
                            text = "SafeSpend sẽ tự động ghi nhận khi có thông báo biến động số dư từ 6 ngân hàng/ví, hoặc bạn có thể bấm nút Ghi thu / chi tiền mặt ở trên.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted
                        )
                    }
                }
            }
        } else {
            items(filteredTransactions, key = { it.id }) { tx ->
                HistoryTransactionRow(tx)
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }

    if (showAddDialog) {
        AddManualTransactionDialog(
            isPlusOrPro = isPlusOrPro,
            onDismiss = { showAddDialog = false },
            onConfirm = { type, amount, note, isSplit ->
                onAddManualTransaction(type, amount, note, isSplit)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun SummaryPill(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF8FAFC))
            .padding(10.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextMuted)
            Text(text = value, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = color)
        }
    }
}

@Composable
private fun HistoryTransactionRow(tx: TransactionRecord) {
    val timeText = remember(tx.timestampMillis) {
        SimpleDateFormat("HH:mm dd/MM", Locale.getDefault()).format(Date(tx.timestampMillis))
    }
    val amountPrefix = if (tx.type == TransactionType.INCOME) "+" else "-"
    val amountColor = when {
        tx.type == TransactionType.INCOME -> SafeGreen
        tx.status == TransactionStatus.PENDING_SPLIT -> PrimaryBlue
        tx.status == TransactionStatus.SETTLED_SPLIT -> TextMuted
        else -> TextDark
    }

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tx.bankName + when (tx.status) {
                        TransactionStatus.PENDING_SPLIT -> " • Chờ hoàn 24h"
                        TransactionStatus.SETTLED_SPLIT -> " • Đã hoàn tiền"
                        TransactionStatus.PERSONAL -> ""
                    },
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = tx.note,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted,
                    maxLines = 2
                )
                Text(text = timeText, style = MaterialTheme.typography.labelSmall, color = TextMuted)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "$amountPrefix${BudgetCalculator.formatVnd(tx.amountVnd)}",
                fontWeight = FontWeight.Bold,
                color = amountColor
            )
        }
    }
}

@Composable
private fun AddManualTransactionDialog(
    isPlusOrPro: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (TransactionType, Long, String, Boolean) -> Unit
) {
    var selectedType by remember { mutableStateOf(TransactionType.EXPENSE) }
    var amountText by remember { mutableStateOf("") }
    var noteText by remember { mutableStateOf("") }
    var isSplitBill by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ghi thu / chi tiền mặt") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (selectedType == TransactionType.EXPENSE) {
                        Button(
                            onClick = { selectedType = TransactionType.EXPENSE },
                            colors = ButtonDefaults.buttonColors(containerColor = SoftAlertOrange),
                            modifier = Modifier.weight(1f)
                        ) { Text("Chi tiêu (-)") }
                        OutlinedButton(
                            onClick = { selectedType = TransactionType.INCOME; isSplitBill = false },
                            modifier = Modifier.weight(1f)
                        ) { Text("Thu nhập (+)") }
                    } else {
                        OutlinedButton(
                            onClick = { selectedType = TransactionType.EXPENSE },
                            modifier = Modifier.weight(1f)
                        ) { Text("Chi tiêu (-)") }
                        Button(
                            onClick = { selectedType = TransactionType.INCOME; isSplitBill = false },
                            colors = ButtonDefaults.buttonColors(containerColor = SafeGreen),
                            modifier = Modifier.weight(1f)
                        ) { Text("Thu nhập (+)") }
                    }
                }

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { input -> amountText = input.filter { it.isDigit() } },
                    label = { Text("Số tiền (đ)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text("Ghi chú (VD: Cơm trưa, Tiền xe)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                if (selectedType == TransactionType.EXPENSE && isPlusOrPro) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Khoản trả hộ / chia tiền (treo 24h)",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextDark
                        )
                        Switch(checked = isSplitBill, onCheckedChange = { isSplitBill = it })
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                val amount = amountText.toLongOrNull() ?: 0L
                if (amount > 0L) {
                    onConfirm(selectedType, amount, noteText, isSplitBill)
                }
            }) {
                Text("Lưu giao dịch")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}
