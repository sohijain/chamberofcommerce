package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class ChangePasswordViewModel(appliction: Application) : MyBaseViewModel(appliction){
    val changepasswordLiveData : MutableLiveData<Boolean> = MutableLiveData()

    fun changepassword(gsonObject: JsonObject){
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getAuthApi()
            val response = request.changepassword(gsonObject)
            if (isResponseSuccess(response)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    changepasswordLiveData.postValue(true)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}