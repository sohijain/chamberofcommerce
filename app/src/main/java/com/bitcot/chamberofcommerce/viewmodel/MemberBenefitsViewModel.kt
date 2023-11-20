package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.BaseApiResponse
import com.bitcot.chamberofcommerce.models.gson.*
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class MemberBenefitsViewModel(application: Application) : MyBaseViewModel(application) {

    val memberBenefitsListingLiveData: MutableLiveData<ArrayList<MemberBenefitsDataList>> = MutableLiveData()
    val createPaymentPlanLiveData: MutableLiveData<CreatePaymentPlanData> = MutableLiveData()
    val addCardLiveData: MutableLiveData<AddCardData> = MutableLiveData()
    val getPayMethodLiveData: MutableLiveData<PaymentMethodData> = MutableLiveData()
    val addPayMethodLiveData: MutableLiveData<String> = MutableLiveData()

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
                    createPaymentPlanLiveData.postValue(apiResponse.createPaymentPlanData)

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
            val response = request?.getPaymentMethod(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    getPayMethodLiveData.postValue(apiResponse.paymentMethodData)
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
    fun addPaymentMethod(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.addPaymentMethod(gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    addPayMethodLiveData.postValue(apiResponse.messages)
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

