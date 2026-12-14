package com.dmst.luongngay

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.dmst.luongngay.data.BudgetRepository
import com.dmst.luongngay.notification.CognitivePauseNotifier
import com.dmst.luongngay.service.BankAppMonitorService
import com.dmst.luongngay.ui.screens.BusinessModelScreen
import com.dmst.luongngay.ui.screens.HomeDashboardScreen
import com.dmst.luongngay.ui.screens.MvpValidationScreen
import com.dmst.luongngay.ui.screens.OnboardingScreen
import com.dmst.luongngay.ui.screens.SettingsScreen
import com.dmst.luongngay.ui.theme.LuongNgayTheme
import com.dmst.luongngay.ui.theme.TextDark
import com.dmst.luongngay.util.PermissionHelper

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repo = BudgetRepository.getInstance(applicationContext)

        setContent {
            LuongNgayTheme {
                val context = LocalContext.current
                val lifecycleOwner = LocalLifecycleOwner.current
                val uiState by repo.uiState.collectAsState()

                var permissions by remember { mutableStateOf(PermissionHelper.checkAll(context)) }
                var forceShowOnboarding by remember { mutableStateOf(false) }
                var selectedTab by remember { mutableIntStateOf(0) }

                val postNotifLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission()
                ) {
                    permissions = PermissionHelper.checkAll(context)
                }

                // Cap nhat quyen va tu dong khoi dong dich vu theo doi khi quay lai app
                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        if (event == Lifecycle.Event.ON_RESUME) {
                            permissions = PermissionHelper.checkAll(context)
                            if (permissions.usageStatsGranted && uiState.budgetState.monitorEnabled) {
                                runCatching { BankAppMonitorService.start(context) }
                            }
                        }
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)
                    onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
                }

                val requestPostNotif = {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        postNotifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        PermissionHelper.openFloatingNotificationSettings(context)
                    }
                }

                if (!uiState.budgetState.onboardingCompleted || forceShowOnboarding) {
                    OnboardingScreen(
                        uiState = uiState,
                        permissions = permissions,
                        onRequestNotificationListener = { PermissionHelper.openNotificationListenerSettings(context) },
                        onRequestUsageStats = { PermissionHelper.openUsageAccessSettings(context) },
                        onRequestPostNotification = requestPostNotif,
                        onRequestFloatingNotifSettings = { PermissionHelper.openFloatingNotificationSettings(context) },
                        onRequestOverlayPermission = { PermissionHelper.openOverlayPermissionSettings(context) },
                        onRequestBatteryOptimization = { PermissionHelper.openBatteryOptimizationSettings(context) },
                        onCompleteWithAllowance = { allowance, rent, utilities, other, meal ->
                            repo.updateAllowanceSettings(allowance, rent, utilities, other, meal)
                            repo.completeOnboarding()
                            forceShowOnboarding = false
                            if (permissions.usageStatsGranted && uiState.budgetState.monitorEnabled) {
                                runCatching { BankAppMonitorService.start(context) }
                            }
                        }
                    )
                } else {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Text(
                                        text = when (selectedTab) {
                                            0 -> "Lương Ngày • Pin Tài Chính"
                                            1 -> "Cài Đặt & Lá Chắn QR"
                                            2 -> "Kiểm Chứng MVP • CH2021"
                                            else -> "Mô Hình Kinh Doanh • BMC"
                                        },
                                        fontWeight = FontWeight.Bold,
                                        color = TextDark
                                    )
                                },
                                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                            )
                        },
                        bottomBar = {
                            NavigationBar(containerColor = Color.White) {
                                NavigationBarItem(
                                    selected = selectedTab == 0,
                                    onClick = { selectedTab = 0 },
                                    icon = { Icon(Icons.Default.BatteryChargingFull, contentDescription = null) },
                                    label = { Text("Pin ngày") }
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 1,
                                    onClick = { selectedTab = 1 },
                                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                                    label = { Text("Cài đặt") }
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 2,
                                    onClick = { selectedTab = 2 },
                                    icon = { Icon(Icons.Default.Science, contentDescription = null) },
                                    label = { Text("Kiểm chứng") }
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 3,
                                    onClick = { selectedTab = 3 },
                                    icon = { Icon(Icons.Default.BusinessCenter, contentDescription = null) },
                                    label = { Text("Mô hình KD") }
                                )
                            }
                        }
                    ) { innerPadding ->
                        val shareReportAction = {
                            val reportText = repo.buildValidationSummaryReport()
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, "Báo cáo Kiểm chứng MVP - Lương Ngày (CH2021)")
                                putExtra(Intent.EXTRA_TEXT, reportText)
                            }
                            context.startActivity(Intent.createChooser(sendIntent, "Chia sẻ báo cáo MVP"))
                        }

                        Box(modifier = Modifier.padding(innerPadding)) {
                            when (selectedTab) {
                                0 -> HomeDashboardScreen(
                                    uiState = uiState,
                                    onUpdateAllowance = repo::updateAllowanceSettings,
                                    onDismissSetupPrompt = repo::dismissSetupPrompt,
                                    onSettlePendingSplit = repo::settlePendingSplit
                                )

                                1 -> SettingsScreen(
                                    uiState = uiState,
                                    permissions = permissions,
                                    onToggleMonitor = { enabled ->
                                        repo.setMonitorEnabled(enabled)
                                        if (enabled && permissions.usageStatsGranted) {
                                            runCatching { BankAppMonitorService.start(context) }
                                        } else if (!enabled) {
                                            BankAppMonitorService.stop(context)
                                        }
                                    },
                                    onToggleBankApp = repo::toggleBankApp,
                                    onClearCooldown = repo::clearCooldown,
                                    onRestartMonitorService = {
                                        if (permissions.usageStatsGranted) {
                                            runCatching { BankAppMonitorService.start(context) }
                                        } else {
                                            PermissionHelper.openUsageAccessSettings(context)
                                        }
                                    },
                                    onRequestNotificationListener = { PermissionHelper.openNotificationListenerSettings(context) },
                                    onRequestUsageStats = { PermissionHelper.openUsageAccessSettings(context) },
                                    onRequestPostNotification = requestPostNotif,
                                    onRequestFloatingNotifSettings = { PermissionHelper.openFloatingNotificationSettings(context) },
                                    onRequestOverlayPermission = { PermissionHelper.openOverlayPermissionSettings(context) },
                                    onRequestBatteryOptimization = { PermissionHelper.openBatteryOptimizationSettings(context) },
                                    onPreviewHeadsUp = {
                                        repo.recordCognitivePauseTriggered()
                                        CognitivePauseNotifier.showCognitivePause(
                                            context,
                                            "MB Bank",
                                            uiState.snapshot
                                        )
                                    },
                                    onOpenPermissionsSetup = { forceShowOnboarding = true }
                                )

                                2 -> MvpValidationScreen(
                                    uiState = uiState,
                                    onSimulateNotification = repo::processIncomingNotification,
                                    onSimulateAllowance = {
                                        repo.processIncomingNotification(
                                            "com.mbmobile",
                                            "MB Bank",
                                            "TK 0987****12 GD: +4.500.000 VND Bo me chuyen tro cap dau thang"
                                        )
                                    },
                                    onQuickDemoExpense = { amount, label ->
                                        repo.addQuickDemoExpense(amount, label)
                                    },
                                    onTriggerCognitivePause = { bankName ->
                                        repo.recordCognitivePauseTriggered()
                                        CognitivePauseNotifier.showCognitivePause(
                                            context,
                                            bankName,
                                            uiState.snapshot
                                        )
                                    },
                                    onAvoidImpulseAction = { repo.recordImpulseAvoided() },
                                    onPauseSplitAction = { repo.markNextOrRecentAsSplitBill() },
                                    onPauseCheckOnlyAction = { repo.activateCooldown(10) },
                                    onSimulateOverspend = { pct -> repo.simulateOverspend(pct) },
                                    onSimulateMidnightRollover = {
                                        val msg = repo.simulateMidnightRollover()
                                        if (!msg.isNullOrBlank()) {
                                            CognitivePauseNotifier.showMorningSummary(context, msg)
                                        }
                                    },
                                    onMarkHypothesisTested = repo::markHypothesisTested,
                                    onRecordFakeDoorInterest = repo::recordFakeDoorInterest,
                                    onResetDemo = repo::resetDemoData,
                                    onSubmitFeedback = repo::addUatFeedback,
                                    onShareReport = shareReportAction
                                )

                                else -> BusinessModelScreen(
                                    uiState = uiState,
                                    onShareReport = shareReportAction
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
