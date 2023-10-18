package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class BusinessViewModel(application: Application) : MyBaseViewModel(application) {

    val BusniessTypeListLiveData: MutableLiveData<ArrayList<BusinessTypeListData>> = MutableLiveData()
    val locationName: MutableLiveData<String> = MutableLiveData()
    val CreateNewBusinessLiveData: MutableLiveData<CreateNewBusinessData?> = MutableLiveData()
    val EditBusinessLiveData: MutableLiveData<CreateNewBusinessData?> = MutableLiveData()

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

            val token = response.body()?.auth?.token
            if (token != null && token !="") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun vieweditbusiness(id: String, gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.business()
            val response = request?.editbusiness(id , gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    EditBusinessLiveData.postValue(apiResponse.createNewBusinessData)

                } else {
                    if (!apiResponse!!.messages.isNullOrEmpty())
                        errorLiveData.postValue(apiResponse.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token !="") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun getBusniessTypeLIst() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).business()
            val response = request?.getBusinessTypeList()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    BusniessTypeListLiveData.postValue(apiResponse.BusinessTypeList)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token !="") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun setLocation() {
        locationName.value = ""
    }
}