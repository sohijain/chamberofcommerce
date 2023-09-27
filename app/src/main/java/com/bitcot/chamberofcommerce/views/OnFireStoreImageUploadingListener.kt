package com.bitcot.chamberofcommerce.views

interface OnFireStoreImageUploadingListener {

    fun onSuccessListener(downloadUrl: String?)

    fun onFailureListener(exceptionMessage : String?)
}