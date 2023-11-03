package com.bitcot.chamberofcommerce.helpers

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.ContentValues.TAG
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import androidx.core.app.TaskStackBuilder
import androidx.core.content.ContextCompat
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.views.MainActivity



class OreoNotificationHelper(context: Context) : ContextWrapper(context) {

    private val CHANNEL_ID = "com.bitcot.chamberofcommerce"
    private val CHANNEL_NAME = "CTax"

    private var notifManager: NotificationManager? = null

    init {
        createChannels()
    }

    private fun createChannels() {

        val hostChannel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT
        )
        hostChannel.enableLights(true)
        hostChannel.lightColor = ContextCompat.getColor(baseContext, R.color.secondary)
        hostChannel.setShowBadge(true)
        hostChannel.lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        getManager().createNotificationChannel(hostChannel)


    }

    //Create the notification that’ll be posted to Channel One//

    public fun getNotification(
        title: String,
        body: String,
        userId: Int?,
        token: String?,
    ): NotificationCompat.Builder {

        Log.d(TAG, "tokennnn $token")

        val resultIntent = if (token?.isNotEmpty() == true) {
            Intent(this, MainActivity::class.java)
        } else {
            Intent(this, MainActivity::class.java)
        }
        Log.d(TAG, "tokennn $token")

        resultIntent.putExtra(KBConstants.USER_ID, userId)
        resultIntent.putExtra(KBConstants.AUTH_TOKEN, token)

        // resultIntent.putExtra(Constants.CLIENT_ID, eventId)

        val resultPendingIntent: PendingIntent? = TaskStackBuilder.create(this).run {
            // Add the intent, which inflates the back stack
            addNextIntentWithParentStack(resultIntent)
            // Get the PendingIntent containing the entire back stack
            getPendingIntent(
                0,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }

        return NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(body)
            .setContentIntent(resultPendingIntent)
            .setSmallIcon(R.drawable.coc)
//            .setLargeIcon(BitmapFactory.decodeResource(resources, R.drawable.logo))
            .setColor(ContextCompat.getColor(this, R.color.white))

            .setAutoCancel(true)
    }

    //Create the notification that’ll be posted to Channel One//
    @RequiresApi(api = Build.VERSION_CODES.O)
    fun getHostNotification(notificationSoundPath: Uri?, hour: Int?): NotificationCompat.Builder? {
        var title = ""
        if (hour != null) {
            if (hour == 17) {
                title = (getString(R.string.app_name))
            } else if (hour == 21) {
                title = getString(R.string.app_name)
            }
        }
        return NotificationCompat.Builder(
            applicationContext,
            CHANNEL_ID
        )
            .setSmallIcon(R.drawable.coc)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(title)
            .setOnlyAlertOnce(true)
            .setAutoCancel(true)
            .setSound(notificationSoundPath)
            .setColor(ContextCompat.getColor(this, R.color.white))
    }


    //Just for checking
    fun notify(id: Int, notification: NotificationCompat.Builder) {
        getManager().notify(id, notification.build())
    }


    private fun getManager(): NotificationManager {
        if (notifManager == null) {
            notifManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        }
        return notifManager as NotificationManager
    }

}