package com.bitcot.chamberofcommerce.helpers

import android.content.ContentValues.TAG
import android.content.Intent
import android.util.Log
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import org.json.JSONObject
import kotlin.random.Random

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

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        Log.d(TAG, "onMessageReceived: " + remoteMessage.data)
        Log.d(TAG, "onMessageReceived: " + remoteMessage.notification!!.body.toString())
        Log.d(TAG, "onMessageReceived: " + remoteMessage.notification!!.title)
        val message = remoteMessage.notification!!.title

      /*  val user_id: Int? = JSONObject(remoteMessage.data.get("aps")).optInt("_id")
        val token = JSONObject(remoteMessage.data.get("aps")).optString("access_token")
*/
        val notificationHelper = OreoNotificationHelper(baseContext)

       // if (token != null) {
            val notificationBuilder = notificationHelper.getNotification(
                "Chamber Of Commerce",
                message!!,0,""
            )


            notificationHelper.notify(Random.nextInt(), notificationBuilder)

       /* } else {
            val notificationBuilder = notificationHelper.getNotification(
                "Chamber Of Commerce",
                message,user_id,null
            )


            notificationHelper.notify(Random.nextInt(), notificationBuilder)

        }*/

/*
        if (remoteMessage.data["aps"]?.let {
                JSONObject(it).optString("t").equals("pre_a")
            } == true) {
            Log.d(
                TAG,
                "onMessageReceived: prescription is ready:::: ${
                    JSONObject(remoteMessage.data.get("aps")).optString("t")
                }"
            )
            updatePrescriptionCount(JSONObject(remoteMessage.data?.get("aps")).optString("t"))
        }
*/
    }

    private fun updatePrescriptionCount(msg: String) {
        val intent = Intent(KBConstants.ACTION_PUSH_NOTIFICATION)
        intent.putExtra("msg", msg)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

}