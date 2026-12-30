package com.dmst.luongngay.service

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.dmst.luongngay.data.BudgetRepository
import com.dmst.luongngay.domain.ParseResult
import com.dmst.luongngay.notification.CognitivePauseNotifier

class BankNotificationListenerService : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val notification = sbn?.notification ?: return
        val packageName = sbn.packageName ?: return
        if (packageName == applicationContext.packageName) return
        if ((notification.flags and Notification.FLAG_GROUP_SUMMARY) != 0) return

        val extras = notification.extras ?: return
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val bigText = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString()
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()
        val textLines = extras.getCharSequenceArray(Notification.EXTRA_TEXT_LINES)
            ?.joinToString(" ") { it.toString() }
        val body = listOfNotNull(bigText, text, textLines)
            .filter { it.isNotBlank() }
            .maxByOrNull { it.length }
            .orEmpty()

        if (title.isBlank() && body.isBlank()) return

        val repo = BudgetRepository.getInstance(applicationContext)
        val result = repo.processIncomingNotification(packageName, title, body)
        if (result is ParseResult.ValidTransaction) {
            val latestState = repo.uiState.value
            if (latestState.budgetState.postTransactionNotifEnabled) {
                CognitivePauseNotifier.showTransactionUpdatedNotification(
                    applicationContext,
                    result.record,
                    latestState.snapshot
                )
            }
        }
    }
}
