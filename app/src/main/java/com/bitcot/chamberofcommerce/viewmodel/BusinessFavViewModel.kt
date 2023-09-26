package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.models.gson.Favorite
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import okhttp3.RequestBody

class BusinessFavViewModel(application: Application) : MyBaseViewModel(application) {
    val businessFavViewModel: MutableLiveData<Favorite> = MutableLiveData()

    //    private var isFavorited: Boolean = false
    fun isFavourite(businessId: String, gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).addremoveFav()
            val response = request?.addRemoveFavorite(businessId, gsonObject)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
//                    isFavorited = !isFavorited
                    businessFavViewModel.postValue(apiResponse.isfav)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
//    fun isFavorite(): Boolean {
//        return isFavorited
//    }

}