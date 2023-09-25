package com.bitcot.chamberofcommerce.views

import android.app.ProgressDialog
import android.content.Context
import android.net.Uri
import android.util.Log
import com.google.firebase.storage.FirebaseStorage
import java.util.Date

class FirebaseStorageManager {
    private val TAG = "FirebaseStorageManager"

    private val mStorageRef = FirebaseStorage.getInstance().reference
    private lateinit var mProgressDialog: ProgressDialog
    fun uploadImage(context: Context, imageFileUri: Uri, imageName: String) {
        mProgressDialog = ProgressDialog(context)
        mProgressDialog.setMessage("Please wait, image being upload")
        val uploadTask = mStorageRef.child("business_logo/$imageName").putFile(imageFileUri)
        uploadTask.addOnSuccessListener {
            Log.e("Frebase", "Image Upload success")
        }.addOnFailureListener {
            Log.e("Frebase", "Image Upload fail")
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