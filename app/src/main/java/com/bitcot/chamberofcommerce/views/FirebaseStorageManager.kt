package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.net.Uri
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.UploadTask

class FirebaseStorageManager(val context: Context,val onFireStoreImageUploadingListener: OnFireStoreImageUploadingListener) {
    private val TAG = FirebaseStorageManager::class.java.simpleName

    private val mStorageRef: StorageReference = FirebaseStorage.getInstance().reference
    private var downloadUrl: String? = ""

    val sharedPrefManager: SharedPrefManager
        get() {
            return SharedPrefManager.getInstance(context)
        }
    fun uploadProfileImage(imageFileUri: Uri, imageName: String) {
        val fileReference = mStorageRef.child("public/user/profile/$imageName")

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

    fun uploadBusinessImage(imageFileUri: Uri, imageName: String) {

        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val fileReference = mStorageRef.child("public/user/$UserId/business/$imageName")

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

    fun uploadBusinessEventImage(imageFileUri: Uri, imageName: String) {

        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val businessId = sharedPrefManager.getPreference(KBConstants.BUSINESS_ID)
        val fileReference = mStorageRef.child("public/user/$UserId/$businessId/offers/$imageName")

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

    fun uploadBusinessOffersImage(imageFileUri: Uri, imageName: String) {

        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val businessId = sharedPrefManager.getPreference(KBConstants.BUSINESS_ID)
        val fileReference = mStorageRef.child("public/user/$UserId/$businessId/offers/$imageName")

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
