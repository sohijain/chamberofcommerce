package com.bitcot.chamberofcommerce

import android.app.Application
import androidx.viewbinding.BuildConfig


class ChamberCommerceApp : Application() {

    companion object {
        var DEBUG = true
    }

    override fun onCreate() {
        super.onCreate()
        registerActivityLifecycleCallbacks(COCAppLifeCycleTracker())

        DEBUG = BuildConfig.DEBUG
    }
}
