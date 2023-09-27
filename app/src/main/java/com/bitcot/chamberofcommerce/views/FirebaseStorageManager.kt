package com.bitcot.chamberofcommerce.views

import android.app.ProgressDialog
import android.content.Context
import android.net.Uri
import android.util.Log
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.UploadTask
import java.util.Date

class FirebaseStorageManager(val onFireStoreImageUploadingListener: OnFireStoreImageUploadingListener) {
    private val TAG = FirebaseStorageManager::class.java.simpleName

    private val mStorageRef: StorageReference = FirebaseStorage.getInstance().reference
    private var downloadUrl: String? = ""

    fun uploadImage(imageFileUri: Uri, imageName: String) {
        val fileReference = mStorageRef.child("business_logo/$imageName")

        val uploadTask: UploadTask = fileReference.putFile(imageFileUri)

        uploadTask.addOnSuccessListener { taskSnapshot ->
            fileReference.downloadUrl.addOnSuccessListener { uri ->
                downloadUrl = uri.toString()
                onFireStoreImageUploadingListener.onSuccessListener(downloadUrl)
            }
        }.addOnFailureListener { exception ->
            onFireStoreImageUploadingListener.onFailureListener(exception.message)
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