package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class BusinessViewModel(application: Application) : MyBaseViewModel(application) {

    val CreateNewBusinessLiveData: MutableLiveData<CreateNewBusinessData?> = MutableLiveData()

    fun CreateNewBusiness(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.business()
            val response = request?.createnewBusiness(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    CreateNewBusinessLiveData.postValue(apiResponse.createNewBusinessData)

                } else {
                    if (!apiResponse!!.messages.isNullOrEmpty())
                        errorLiveData.postValue(apiResponse.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}