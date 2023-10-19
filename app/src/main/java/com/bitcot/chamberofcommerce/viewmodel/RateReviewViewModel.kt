package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.RateReview
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class RateReviewViewModel(application: Application): MyBaseViewModel(application) {
    val rateReviewViewModel: MutableLiveData<RateReview> = MutableLiveData()

    fun rating(id: String,gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getRating()
            val response = request?.getRating(id,gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    rateReviewViewModel.postValue(apiResponse.review)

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