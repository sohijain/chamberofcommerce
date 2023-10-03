package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.models.gson.EventDetailBody
import com.bitcot.chamberofcommerce.models.gson.EventDetailData
import com.bitcot.chamberofcommerce.models.gson.Favorite
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


class EventDetailViewModel (application: Application): MyBaseViewModel(application) {
    val eventDetailLiveData: MutableLiveData<EventDetailBody> = MutableLiveData()

    fun getEventdetail(id: String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getEvents()
            val response = request?.getEventDetails(id)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                     eventDetailLiveData .postValue(apiResponse.geteventdetailLiveData)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }

    }
}
