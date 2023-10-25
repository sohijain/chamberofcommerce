package com.bitcot.chamberofcommerce.helpers

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class PushListenerService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCMToken", "Received FCM token: $token")

        FirebaseMessaging.getInstance().token
            .addOnCompleteListener(OnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w(
                        "Message",
                        "Fetching FCM registration token failed",
                        task.exception
                    )
                    return@OnCompleteListener
                }
                val token = task.result
                Log.d(
                    "Message",
                    "Registering push notifications token: $token"
                )

                if (applicationContext != null) {
                    SharedPrefManager.getInstance(applicationContext)
                        .setPreference(KBConstants.PUSH_NOTIFCATIONS, token)
                }
            })
    }
}