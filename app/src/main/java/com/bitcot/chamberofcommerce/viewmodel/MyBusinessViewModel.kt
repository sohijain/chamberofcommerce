package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessListing
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.models.gson.ReviewsList
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class MyBusinessViewModel(application: Application):MyBaseViewModel(application) {
    val myBusinessLiveData: MutableLiveData<ArrayList<MyActivityListData>> = MutableLiveData()
    val myBusinessLiveDataObject: MutableLiveData<JsonObject> = MutableLiveData()
    val myeventLiveData: MutableLiveData<ArrayList<MyActivityListData>> = MutableLiveData()
    val myofferLiveData: MutableLiveData<ArrayList<MyActivityListData>> = MutableLiveData()

    fun getReviewList() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getMyBusiness()
            val response = request?.getMyBusiness()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                  //  myBusinessLiveData.postValue(apiResponse.bodyObject1)
                    myBusinessLiveDataObject.postValue(apiResponse.bodyObject1)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token != "") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun geteventList() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getMyBusiness()
            val response = request?.getMyevent()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    myeventLiveData.postValue(apiResponse.myeventList)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun getofferList() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getMyBusiness()
            val response = request?.getMyoffer()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    myofferLiveData.postValue(apiResponse.myOffersList)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}

