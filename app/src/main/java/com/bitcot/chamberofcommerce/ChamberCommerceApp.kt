package com.bitcot.chamberofcommerce

import android.app.Application
import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.viewbinding.BuildConfig
import com.bitcot.chamberofcommerce.constants.KBConstants.USER
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.google.android.libraries.places.api.Places
import com.google.gson.Gson


class ChamberCommerceApp : Application() {

    companion object {
        var DEBUG = true

        fun getUser(context: Context): LoginData? {
            val user = SharedPrefManager.getInstance(context).getPreference(USER)
            val loginData = Gson().fromJson<LoginData>(user, LoginData::class.java)
            if (loginData != null) {
                return loginData
            }
            return null
        }
    }


    override fun onCreate() {
        super.onCreate()
        registerActivityLifecycleCallbacks(COCAppLifeCycleTracker())
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        if (!Places.isInitialized()) {
            Places.initialize(
                this,
                getString(R.string.map_key)
            )
        }
        DEBUG = BuildConfig.DEBUG
    }


}
