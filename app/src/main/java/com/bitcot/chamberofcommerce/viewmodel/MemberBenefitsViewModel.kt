package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.AddCardData
import com.bitcot.chamberofcommerce.models.gson.ContactUsData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.models.gson.MemberBenefitsDataList
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class MemberBenefitsViewModel(application: Application) : MyBaseViewModel(application) {

    val memberBenefitsListingLiveData: MutableLiveData<ArrayList<MemberBenefitsDataList>> = MutableLiveData()
    val createPaymentPlanLiveData: MutableLiveData<ArrayList<MemberBenefitsDataList>> = MutableLiveData()
    val addCardLiveData: MutableLiveData<AddCardData> = MutableLiveData()

    fun getMemberBenefitsListing() {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.getmembershipbenefits()
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    memberBenefitsListingLiveData.postValue(apiResponse.memberbenefitsList)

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

    fun createPaymentPlan(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.createPaymentPlan(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    createPaymentPlanLiveData.postValue(apiResponse.memberbenefitsList)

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

    fun saveCard(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.saveCard(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    addCardLiveData.postValue(apiResponse.addCardData)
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
    fun getPaymentMethod(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.saveCard(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    addCardLiveData.postValue(apiResponse.addCardData)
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


}

