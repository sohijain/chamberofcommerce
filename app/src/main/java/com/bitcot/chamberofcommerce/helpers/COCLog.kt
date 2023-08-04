package com.bitcot.chamberofcommerce.helpers

import android.util.Log
import com.bitcot.chamberofcommerce.ChamberCommerceApp

object COCLog {

    fun e(TAG: String, MESSAGE: String) {
        if (ChamberCommerceApp.DEBUG)
            Log.e(TAG, MESSAGE)
    }

    fun d(TAG: String, MESSAGE: String) {
        if (ChamberCommerceApp.DEBUG)
            Log.d(TAG, MESSAGE)
    }

    fun i(TAG: String, MESSAGE: String) {
        if (ChamberCommerceApp.DEBUG)
            Log.i(TAG, MESSAGE)
    }

    fun v(TAG: String, MESSAGE: String) {
        if (ChamberCommerceApp.DEBUG)
            Log.v(TAG, MESSAGE)
    }

    fun w(TAG: String, MESSAGE: String) {
        if (ChamberCommerceApp.DEBUG)
            Log.w(TAG, MESSAGE)
    }
}