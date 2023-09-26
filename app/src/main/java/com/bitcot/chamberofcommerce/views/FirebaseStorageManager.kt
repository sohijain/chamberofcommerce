package com.bitcot.chamberofcommerce.views

import android.app.ProgressDialog
import android.content.Context
import android.net.Uri
import android.util.Log
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.UploadTask
import java.util.Date

class FirebaseStorageManager {
    private val TAG = "FirebaseStorageManager"

    private val mStorageRef: StorageReference = FirebaseStorage.getInstance().reference

    fun uploadImage(context: Context, imageFileUri: Uri, imageName: String) {
        val fileReference = mStorageRef.child("business_logo/$imageName")

        val uploadTask: UploadTask = fileReference.putFile(imageFileUri)

        uploadTask.addOnSuccessListener { taskSnapshot ->
            // Get the download URL
            fileReference.downloadUrl.addOnSuccessListener { uri ->
                val downloadUrl = uri.toString()

                // Log the URL (you can remove this if you don't need it)
                Log.d(TAG, "Image Upload success. Download URL: $downloadUrl")


                // You can handle the download URL as needed here
            }
        }.addOnFailureListener { exception ->
            Log.e(TAG, "Image Upload fail. Error: ${exception.message}")
        }
    }
}

class FirebaseStorageManagerProfile {
    private val TAG = "FirebaseStorageManager"

    private val mStorageRef = FirebaseStorage.getInstance().reference
    private lateinit var mProgressDialog: ProgressDialog
    fun profileImage(context: Context, imageFileUri: Uri, imageName: String) {
        mProgressDialog = ProgressDialog(context)
        mProgressDialog.setMessage("Please wait, image being upload")
        val uploadTask = mStorageRef.child("profile_image/$imageName").putFile(imageFileUri)
        uploadTask.addOnSuccessListener {
            Log.e("Frebase", "Image Upload success")
        }.addOnFailureListener {
            Log.e("Frebase", "Image Upload fail")
        }
    }
}