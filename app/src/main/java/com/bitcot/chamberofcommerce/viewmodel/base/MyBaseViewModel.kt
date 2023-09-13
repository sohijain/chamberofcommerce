package com.bitcot.chamberofcommerce.viewmodel.base

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.models.ErrorResponse
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import org.json.JSONException
import org.json.JSONObject
import retrofit2.Response
import kotlin.coroutines.CoroutineContext

open class MyBaseViewModel(application: Application) : AndroidViewModel(application),
    CoroutineScope {
    override val coroutineContext: CoroutineContext
        get() = Dispatchers.IO + rootJob

    protected val TAG: String = this.javaClass.simpleName

    protected var errorLiveData = MutableLiveData<String?>()

    // ...because this is what we'll want to expose
    val errorMediatorLiveData = MediatorLiveData<String?>()

    var isLoading = MutableLiveData<LoaderStatus>()

    val rootJob = Job()

    protected val handler = CoroutineExceptionHandler { _, exception ->
        isLoading.postValue(LoaderStatus.failed)
        errorLiveData.postValue(exception.message)
        exception.printStackTrace()
    }

    protected val retrofitManager: RetrofitManager by lazy {
        RetrofitManager.getInstance(
            getApplication()
        )
    }


    init {
        errorMediatorLiveData.addSource(errorLiveData) { result: String? ->
            result?.let {
                errorMediatorLiveData.value = result
            }
        }
    }


    protected val exceptionHandler: CoroutineContext =
        CoroutineExceptionHandler { coroutineContext, throwable ->
            isLoading.postValue(LoaderStatus.failed)
            errorLiveData.postValue(throwable.message)
            throwable.printStackTrace()
        }


    //Remote config
    /*protected val remoteConfig: FirebaseRemoteConfig by lazy {
        val remoteConfig = FirebaseRemoteConfig.getInstance()
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(
                getApplication<com.resmed.mynight.MyNightDriveApp>().resources.getInteger(
                    R.integer.REMOTE_CONFIG_INTERVAL_SECONDS
                ).toLong()
            )
            .build()
        remoteConfig.setConfigSettingsAsync(configSettings)
        return@lazy remoteConfig
    }*/


    protected fun getGsonObject(obj: JSONObject): JsonObject {
        val jsonParser = JsonParser()
        return jsonParser.parse(obj.toString()) as JsonObject
    }

    protected fun <T : Any> isResponseSuccess(response: Response<T>): Boolean {
        if (!response.isSuccessful) {
            isLoading.postValue(LoaderStatus.failed)
            if (response.errorBody() != null) {
                val jsonString = response.errorBody()!!.string()
                if (jsonString.contains("{")) {
                    try {
                        // Parse the JSON string into a JSON object
                        val jsonObject = JSONObject(jsonString)

                        // Extract the value of the "messages" field
                        val messages = jsonObject.getString("messages")
                        // Now, 'messages' contains the value "Firebase: Error (auth/user-not-found)."

                        errorLiveData.postValue(messages)

                        // You can use 'messages' as needed in your Kotlin Android application.
                    } catch (e: JSONException) {
                        // Handle any JSON parsing errors here
                        e.printStackTrace()
                    }

                    /*  val errorModel = ErrorResponse(jsonString)
                      if (errorModel?.messages != null) {
                          errorLiveData.postValue(errorModel?.messages)
                      } else {
                          errorLiveData.postValue(errorModel.messages)

                      }*/
                } else {
                    errorLiveData.postValue(response.message())
                }
            } else if (!response.message().isEmpty())
                errorLiveData.postValue(response.message())
            else
                errorLiveData.postValue(getApplication<ChamberCommerceApp>().getString(R.string.something_wrong))
        }
        return response.isSuccessful
    }


    override fun onCleared() {
        super.onCleared()
        rootJob.cancel()
    }
}