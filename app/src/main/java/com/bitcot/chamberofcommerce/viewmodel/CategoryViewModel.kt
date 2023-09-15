package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class CategoryViewModel(application: Application) : MyBaseViewModel(application)  {
    val timeLiveData : MutableLiveData<String> = MutableLiveData()
    var addCategoryLiveData : MutableLiveData<CategoryData> = MutableLiveData()

    fun viewaddCategory(gsonObject: JsonObject){
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.category()
            val response = request?.addCategory(gsonObject)
            if (isResponseSuccess(response!!)){
                val apiResponse = response.body()
                if (apiResponse!!.status == true){
                    addCategoryLiveData.postValue(apiResponse.addCategory)
                }else{
                    errorLiveData.postValue(apiResponse.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun updateTime(){
        timeLiveData.value =""
    }
}