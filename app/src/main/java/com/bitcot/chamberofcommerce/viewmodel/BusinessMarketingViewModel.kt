package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessMarketingData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import retrofit2.http.Query

class BusinessMarketingViewModel(application: Application) : MyBaseViewModel(application) {

    val businessMarketingLiveData: MutableLiveData<ArrayList<BusinessMarketingListData>> =
        MutableLiveData()
    val createNewBusinessMarketingLiveData: MutableLiveData<CreateNewBusinessMarketingData> =
        MutableLiveData()

    fun getBusinessMarketingList(limit: Int, offset : Int, eventType: Int,filter_by_category:String?=null,filter_by_start_date:String?=null,filter_by_end_date:String?=null, filterByDateStatus: String?) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.getBusinessMarketingListApi(limit,offset.toString(), eventType, filter_by_category,filter_by_start_date,filter_by_end_date, filterByDateStatus)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessMarketingLiveData.postValue(apiResponse.businessList)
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


    fun createNewBusinessMarketing(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).business()
            val response = request?.createBusinessMarketingApi(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    createNewBusinessMarketingLiveData.postValue(apiResponse.createNewBusinessMarketingData)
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

    fun viewsearch( eventType: Int,seachText : String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.searchoffer(eventType,seachText)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessMarketingLiveData.postValue(apiResponse.businessList)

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
}