package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.models.gson.BusinessListingData
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class BusinessListingViewModel(application: Application):MyBaseViewModel(application) {

    val businessListingLiveData: MutableLiveData<ArrayList<BusinessListingData>> = MutableLiveData()

    fun getBusinessListing() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.getBusinessListing()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessListingLiveData.postValue(apiResponse.businessList)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}

