package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.models.gson.ContactUsData
import com.bitcot.chamberofcommerce.models.gson.LogOutData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class LogOutViewModel(application: Application) : MyBaseViewModel(application) {
    val logOutLiveData: MutableLiveData<Boolean> = MutableLiveData()

    fun logOut() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getLogOutApi()
            val response = request?.logout()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    logOutLiveData.postValue(apiResponse.status)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}