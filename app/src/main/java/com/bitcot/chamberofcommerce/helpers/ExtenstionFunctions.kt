package com.bitcot.chamberofcommerce.helpers

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import java.io.ByteArrayOutputStream


fun Bitmap.toBase64(): String {
    val outputStream = ByteArrayOutputStream()
    this.compress(Bitmap.CompressFormat.WEBP, 100, outputStream)
    return Base64.encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)
}

fun base64ToBitMap(base64Image: String?): Bitmap? {
    return try {
        if (base64Image == null) {
            return null
        }

        val decodedString: ByteArray = Base64.decode(base64Image, Base64.DEFAULT)
        val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
        decodedByte
    } catch (e: IllegalArgumentException) {
        e.printStackTrace()
        null
    }

}