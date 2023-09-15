package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(appliction: Application) : MyBaseViewModel(appliction) {
    val forgotLiveData: MutableLiveData<String> = MutableLiveData()

    fun viewForgot(gsonObject: JsonObject) {

        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getAuthApi()
            val response = request.forgotpassword(gsonObject)
            val apiResponse = response.body()
            if (isResponseSuccess(response)) {
                if (apiResponse?.status == true) {
                    forgotLiveData.postValue("Password reset email sent. Check your inbox.")
                } else if (apiResponse?.status == false) {
                    errorLiveData.postValue(apiResponse.messages)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            } else {
              //  errorLiveData.postValue(apiResponse?.message)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}