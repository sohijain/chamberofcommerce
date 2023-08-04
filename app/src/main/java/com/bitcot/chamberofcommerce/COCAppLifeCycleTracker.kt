package com.bitcot.chamberofcommerce

import android.app.Activity
import android.app.Application
import android.os.Bundle
import com.bitcot.chamberofcommerce.helpers.COCLog
import java.util.*

class COCAppLifeCycleTracker : Application.ActivityLifecycleCallbacks {

    private val TAG = "COCLifeCycleTracker"
    private var numStarted = 0

    override fun onActivityPaused(activity: Activity) {
    }

    override fun onActivityStarted(activity: Activity) {
        if (numStarted == 0) {
            // app went to foreground
            COCLog.i(TAG, activity.componentName.className + " came to foreground")

            val currentLanguage = Locale.getDefault().getLanguage()

        }
        numStarted++
    }

    override fun onActivityDestroyed(activity: Activity) {
        COCLog.i(TAG, activity.componentName.className + " went to Destroyed")
    }

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
    }

    override fun onActivityStopped(activity: Activity) {
        numStarted--
        if (numStarted == 0) {
            // app went to background
            COCLog.i(TAG, activity.componentName.className + " went to backGround")
        }
    }

    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
    }

    override fun onActivityResumed(activity: Activity) {
    }
}