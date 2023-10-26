package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class ChangePasswordViewModel(appliction: Application) : MyBaseViewModel(appliction){
    val changepasswordLiveData : MutableLiveData<Boolean> = MutableLiveData()

    fun changepassword(gsonObject: JsonObject){
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getAuthApi()
            val response = request.changepassword(gsonObject)
            if (isResponseSuccess(response)){
                val apiResponse = response.body()
                try {
                    val loginData: LoginData = apiResponse?.loginData!!
                    val gson = Gson()
                    val user = gson.toJson(loginData)
                    SharedPrefManager.getInstance(getApplication()).setPreference(KBConstants.USER, user)
                    SharedPrefManager.getInstance(getApplication()).setPreference(KBConstants.USER_ID, loginData._id?:"")
                    if(loginData.ownBusiness!!.size>0){
                        SharedPrefManager.getInstance(getApplication()).setPreference(KBConstants.BUSINESS_ID, loginData.ownBusiness?.get(0)?._id?:"")
                        SharedPrefManager.getInstance(getApplication())
                            .setPreference(Constants.HAS_OWN_BUSINESS, true)
                    }
                    SharedPrefManager.getInstance(getApplication()).setPreference(KBConstants.AUTH_TOKEN, loginData.access_token)
                    Log.i(TAG,"token..."+loginData.access_token)
                    changepasswordLiveData.postValue(true)
                }catch (e: Exception) {
                    e.printStackTrace()
                    isLoading.postValue(LoaderStatus.success)
                }
            }else{
                isLoading.postValue(LoaderStatus.success)
            }
        }
    }
}