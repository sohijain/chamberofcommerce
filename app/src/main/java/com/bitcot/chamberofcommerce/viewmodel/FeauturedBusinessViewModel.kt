package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class FeauturedBusinessViewModel(application: Application): MyBaseViewModel(application) {

    val featuredListingLiveData: MutableLiveData<ArrayList<Listing>> = MutableLiveData()
    val businessfeaturedLiveData: MutableLiveData<ArrayList<BusinessMarketingListData>> =
        MutableLiveData()


    fun viewfeautured(is_featured : String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.featuredbusiness(is_featured)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    featuredListingLiveData.postValue(apiResponse.businessList)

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

    fun getofferfeaturedList(gsonObject: Int, isFeatured: Int, eventType: Int,filter_by_category:String?=null) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.getofferfeaturedListApi(gsonObject, isFeatured, eventType, filter_by_category)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessfeaturedLiveData.postValue(apiResponse.businessList)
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
