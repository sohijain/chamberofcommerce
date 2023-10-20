package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.ContactUsData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class ContactUsViewModel(application: Application) : MyBaseViewModel(application) {
     val contactListLiveData: MutableLiveData<ContactUsData> = MutableLiveData()

    fun getContactDetail(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getContactDetails()
            val response = request?.getContactDetails(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse!!.status == true) {
                    contactListLiveData.postValue(apiResponse.contactUsData)
                } else {
                    errorLiveData.postValue(apiResponse.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token != "") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }


}