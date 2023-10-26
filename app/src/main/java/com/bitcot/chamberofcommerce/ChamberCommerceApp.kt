package com.bitcot.chamberofcommerce

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.constants.KBConstants.USER
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.google.android.libraries.places.api.Places
import com.google.firebase.FirebaseApp
import com.google.gson.Gson


class ChamberCommerceApp : Application() {

    companion object {
        var DEBUG = true
        var authToken: String? =
            null  // Variable to hold the authentication token of loggedIn user

        fun getUser(context: Context): LoginData? {
            val user = SharedPrefManager.getInstance(context).getPreference(USER)
            val loginData = Gson().fromJson<LoginData>(user, LoginData::class.java)
            if (loginData != null) {
                return loginData
            }
            return null
        }

        fun getAuthToken(context: Context): String? {
            authToken = SharedPrefManager.getInstance(context)
                .getPreference(KBConstants.AUTH_TOKEN)
            if (authToken == null || authToken.equals("null")) {
                authToken = ""
            }
            Log.i("APP Token","authToken..."+authToken)
            return authToken
        }

    }


    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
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
