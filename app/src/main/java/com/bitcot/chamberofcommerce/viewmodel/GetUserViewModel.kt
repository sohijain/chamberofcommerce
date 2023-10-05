package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class GetUserViewModel(application: Application) : MyBaseViewModel(application) {

    val getUserLiveData: MutableLiveData<GetUserData> = MutableLiveData()
    val updateUserLiveData: MutableLiveData<GetUserData> = MutableLiveData()

    fun getUser(id: String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.userData()
            val response = request?.getUser(id)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    getUserLiveData.postValue(apiResponse.getUserLiveData)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun updateUser(id: String,gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.userData()
            val response = request?.updateUser(id,gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    updateUserLiveData.postValue(apiResponse.getUserLiveData)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
    fun generateToken(token: String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.userData()
            val response = request?.generateToken(token)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    getUserLiveData.postValue(apiResponse.getUserLiveData)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

}