package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

//class OffersViewModel(application: Application):MyBaseViewModel(application) {
//    val offersLiveData: MutableLiveData<ArrayList<BusinessMarketingListData>> = MutableLiveData()
//
//    fun getofferList(
//        limit: Int, offset: Int, event_type: Int, filter_by_category: String? = null
//    ) {
//        CoroutineScope(exceptionHandler).launch {
//            isLoading.postValue(LoaderStatus.loading)
//            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
//            val response = request?.getBusinessMarketingListApi(
//                limit,
//                offset.toString(),
//                event_type,
//                filter_by_category,
//                filter_by_end_date
//            )
//            if (isResponseSuccess(response!!)) {
//                val apiResponse = response.body()
//                if (apiResponse?.status == true) {
//                    offersLiveData.postValue(apiResponse.businessList)
//                } else {
//                    errorLiveData.postValue(apiResponse?.messages)
//                }
//            }
//            val token = response.body()?.auth?.token
//            if (token!=null && token!= ""){
//                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
//        }
//            isLoading.postValue(LoaderStatus.success)
//        }
//    }
//
//    fun viewsearch( eventType: Int,seachText : String) {
//        CoroutineScope(exceptionHandler).launch {
//            isLoading.postValue(LoaderStatus.loading)
//            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
//            val response = request?.searchoffer(eventType,seachText)
//            if (isResponseSuccess(response!!)) {
//                val apiResponse = response.body()
//                if (apiResponse?.status == true) {
//                    offersLiveData.postValue(apiResponse.businessList)
//
//                } else {
//                    errorLiveData.postValue(apiResponse?.messages)
//                }
//            }
//            val token = response.body()?.auth?.token
//            if (token != null && token !="") {
//                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
//            }
//            isLoading.postValue(LoaderStatus.success)
//        }
//    }
//}