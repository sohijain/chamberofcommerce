package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : MyBaseViewModel(application) {
    val loginLiveData: MutableLiveData<Boolean> = MutableLiveData()
    val signUPLiveData: MutableLiveData<Boolean> = MutableLiveData()
    val getUserLiveData: MutableLiveData<GetUserData> = MutableLiveData()

    fun viewLogin(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getAuthApi()
            val response = request.login(gsonObject)
            if (isResponseSuccess(response)) {
                val apiResponse = response.body()
                try {
                    val loginData: LoginData = apiResponse?.loginData!!
                    val gson = Gson()
                    val user = gson.toJson(loginData)
                    SharedPrefManager.getInstance(getApplication())
                        .setPreference(KBConstants.USER, user)
                    SharedPrefManager.getInstance(getApplication())
                        .setPreference(KBConstants.USER_ID, loginData._id ?: "")
                    if (loginData.ownBusiness!!.size > 0) {
                        SharedPrefManager.getInstance(getApplication()).setPreference(
                            KBConstants.BUSINESS_ID,
                            loginData.ownBusiness?.get(0)?._id ?: ""
                        )
                        SharedPrefManager.getInstance(getApplication())
                            .setPreference(Constants.HAS_OWN_BUSINESS, true)
                    }
                    if (loginData.subscriptionActivePlan != null) {
                        if (loginData.subscriptionActivePlan!!.planDetails!!.title.equals("Premium Business Advantage")) {
                            SharedPrefManager.getInstance(getApplication())
                                .setPreference(Constants.PLAN_PURCHASE, true)
                        }
                    }
                    SharedPrefManager.getInstance(getApplication())
                        .setPreference(KBConstants.AUTH_TOKEN, loginData.access_token)
                    Log.i(TAG, "token..." + loginData.access_token)
                    loginLiveData.postValue(true)
                } catch (e: Exception) {
                    errorLiveData.postValue("Invalid User Credentials")
                    isLoading.postValue(LoaderStatus.success)
                }
            } else {
                errorLiveData.postValue("Invalid User Credentials")
                isLoading.postValue(LoaderStatus.success)
            }
        }
//            isLoading.postValue(LoaderStatus.success)
    }

    fun viewregister(gsonObject: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.getAuthApi()
            val response = request.register(gsonObject)
            val apiResponse = response.body()
            if (isResponseSuccess(response)) {
                try {
                    val loginData: LoginData = apiResponse?.loginData!!
                    val gson = Gson()
                    val user = gson.toJson(loginData)
                    SharedPrefManager.getInstance(getApplication())
                        .setPreference(KBConstants.USER, user)
                    SharedPrefManager.getInstance(getApplication())
                        .setPreference(KBConstants.USER_ID, loginData._id ?: "")
                    if (loginData.ownBusiness != null) {
                        if (loginData.ownBusiness!!.size > 0) {
                            SharedPrefManager.getInstance(getApplication()).setPreference(
                                KBConstants.BUSINESS_ID,
                                loginData.ownBusiness?.get(0)?._id ?: ""
                            )
                            SharedPrefManager.getInstance(getApplication())
                                .setPreference(Constants.HAS_OWN_BUSINESS, true)
                        }
                    }
                    SharedPrefManager.getInstance(getApplication())
                        .setPreference(KBConstants.AUTH_TOKEN, loginData.access_token)
                    signUPLiveData.postValue(true)
                } catch (e: Exception) {
                    e.printStackTrace()
                    isLoading.postValue(LoaderStatus.success)
                }
            } else {
                // errorLiveData.postValue(apiResponse?.message)
                isLoading.postValue(LoaderStatus.success)
            }
        }
//            isLoading.postValue(LoaderStatus.success)
    }

    fun generateToken(token: JsonObject) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getAuthApi()
            //    val request = retrofitManager.getAuthApi()
            val response = request?.generateToken(token)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    getUserLiveData.postValue(apiResponse.getUserLiveData)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

}