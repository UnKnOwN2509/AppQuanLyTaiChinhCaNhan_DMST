package com.dmst.luongngay

import android.app.Application
import com.dmst.luongngay.notification.CognitivePauseNotifier
import com.dmst.luongngay.worker.MidnightRecalibrationWorker

class LuongNgayApp : Application() {
    override fun onCreate() {
        super.onCreate()
        CognitivePauseNotifier.ensureChannels(this)
        MidnightRecalibrationWorker.scheduleDaily(this)
    }
}
