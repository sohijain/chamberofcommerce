package com.bitcot.chamberofcommerce.constants

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Log
import java.text.SimpleDateFormat

object Utils {


    fun getFileNameFromUri(context: Context, uri: Uri): String {
        var result: String? = null
        if (uri.scheme == "content") {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor.use { cursor ->
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME))
                }
            }
        }
        if (result == null) {
            result = uri.path
            val cut = result?.lastIndexOf('/')
            if (cut != -1) {
                result = result?.substring(cut!! + 1)
            }
        }
        return result ?: "unknown"
    }

    fun getTimeAgo(time: Long, ctx: Context?): String? {
        val SECOND_MILLIS = 1000
        val MINUTE_MILLIS = 60 * SECOND_MILLIS
        val HOUR_MILLIS = 60 * MINUTE_MILLIS
        val DAY_MILLIS = 24 * HOUR_MILLIS

        var time = time
        if (time < 1000000000000L) {
            time *= 1000
        }
        val now: Long = System.currentTimeMillis()
        if (time > now || time <= 0) {
            return null
        }

        val diff = now - time
        return if (diff < MINUTE_MILLIS) {
            "just now"
        } else if (diff < 2 * MINUTE_MILLIS) {
            "a minute ago"
        } else if (diff < 50 * MINUTE_MILLIS) {
            (diff / MINUTE_MILLIS).toString() + " minutes ago"
        } else if (diff < 90 * MINUTE_MILLIS) {
            "an hour ago"
        } else if (diff < 24 * HOUR_MILLIS) {
            (diff / HOUR_MILLIS).toString() + " hours ago"
        } else if (diff < 48 * HOUR_MILLIS) {
            "yesterday"
        } else {
            (diff / DAY_MILLIS).toString() + " days ago"
        }
    }

    fun convertTimeTo24HourFormat(time12Hour: String): String {
        val inputFormat = SimpleDateFormat("hh:mm a")
        val outputFormat = SimpleDateFormat("HH:mm")
        try {
            val date = inputFormat.parse(time12Hour)
            if (date != null) {
                val time = outputFormat.format(date)
                Log.d("TAG", "setupData: dayTimeDataList.time  :: $time")
                return time
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return time12Hour
    }

    fun convertTimeTo12HourFormat(time24Hour: String): String {
        val inputFormat = SimpleDateFormat("HH:mm")
        val outputFormat = SimpleDateFormat("hh:mm")
        try {
            val date = inputFormat.parse(time24Hour)
            if (date != null) {
                return outputFormat.format(date)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return time24Hour
    }


}




