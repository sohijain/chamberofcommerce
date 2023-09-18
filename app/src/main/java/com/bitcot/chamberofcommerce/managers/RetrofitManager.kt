package com.bitcot.chamberofcommerce.managers

import android.content.Context
import android.content.ContextWrapper
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.COCEnv
import com.bitcot.chamberofcommerce.managers.utils.ConnectivityInterceptor
import com.bitcot.chamberofcommerce.models.AddCategoryApiResponse
import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.bitcot.chamberofcommerce.models.ForgotApiResponse
import com.bitcot.chamberofcommerce.models.GetUserApiResponse
import com.bitcot.chamberofcommerce.models.LoginApiResponse
import com.bitcot.chamberofcommerce.repository.AuthApi
import com.bitcot.chamberofcommerce.repository.BusinessApi
import com.bitcot.chamberofcommerce.repository.CategoryApi
import com.bitcot.chamberofcommerce.repository.ProfileApi
import com.google.gson.GsonBuilder
//import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import java.util.concurrent.TimeUnit

class RetrofitManager(context: Context) : ContextWrapper(context){

    companion object {
        private var INSTANCE: RetrofitManager? = null
        private lateinit var retrofit: Retrofit
        private var bussinessRetrofit: Retrofit? = null

        fun getInstance(context: Context): RetrofitManager {
            if (INSTANCE == null) {
                initManager(context)
            }
            return INSTANCE!!;
        }
        private fun initManager(context: Context) {
            INSTANCE = RetrofitManager(context)

            val interceptor = Interceptor { chain ->
                val request = chain.request().newBuilder()
                        .addHeader("content-type", "application/json")
                        .build()

                chain.proceed(request)
            }

            val httpClient: OkHttpClient.Builder =
                OkHttpClient.Builder().addInterceptor(interceptor)
                    .addInterceptor(ConnectivityInterceptor(context))

            if (!COCEnv.PROD_MODE.equals(context.getString(R.string.environment))) {
                val logInterceptor = HttpLoggingInterceptor()
                logInterceptor.level = HttpLoggingInterceptor.Level.BODY
                httpClient.addInterceptor(logInterceptor)
            }

            val gson = GsonBuilder()
                .registerTypeAdapter(
                    LoginApiResponse::class.java,
                    LoginApiResponse.LoginApiDeserializer()
                )
                .registerTypeAdapter(
                    ForgotApiResponse::class.java,
                    ForgotApiResponse.ForgotApiDeserializer()
                )
                .registerTypeAdapter(
                    AddCategoryApiResponse::class.java,
                    AddCategoryApiResponse.AddCategoryApiDeserializer()
                )
                .registerTypeAdapter(
                    CreateNewBusinessApiResponse::class.java,
                    CreateNewBusinessApiResponse.CreateNewBusinessDeserializer()
                )
                .registerTypeAdapter(
                    GetUserApiResponse::class.java,
                    GetUserApiResponse.getUserDeserilaizer()
                )
//                .registerTypeAdapter(
//                    BusinessListApiResponse::class.java,
//                    BusinessListApiResponse.BusinessListApiResponseDeserializer()
//                )

                .create()

            retrofit = Retrofit.Builder()
                .baseUrl(context.getString(R.string.base_url))// + context.getString(R.string.url_version))
                .addConverterFactory(GsonConverterFactory.create(gson))
//                .addCallAdapterFactory(CoroutineCallAdapterFactory())
                .client(httpClient.build())
                .build()

        }

        private fun getUserRetrofit(context: Context): Retrofit {

            if (bussinessRetrofit == null) {
                val interceptor = Interceptor { chain ->
                    val request = chain.request().newBuilder().header("Accept", "*/*")
                        .header("Content-Type", "application/json")
                        .build()

                    chain.proceed(request)
                }
                val gson = GsonBuilder()
                    .registerTypeAdapter(
                        AddCategoryApiResponse::class.java,
                        AddCategoryApiResponse.AddCategoryApiDeserializer()
                    )
                    .registerTypeAdapter(
                        CreateNewBusinessApiResponse::class.java,
                        CreateNewBusinessApiResponse.CreateNewBusinessDeserializer()
                    )
                    .registerTypeAdapter(
                        GetUserApiResponse::class.java,
                        GetUserApiResponse.getUserDeserilaizer()
                    )
                    .create()


                val httpClient: OkHttpClient.Builder =
                    OkHttpClient.Builder().addInterceptor(interceptor)
                        .addInterceptor(ConnectivityInterceptor(context))
                        .followRedirects(false)
                        .connectTimeout(200, TimeUnit.SECONDS).readTimeout(200, TimeUnit.SECONDS);

                if (ChamberCommerceApp.DEBUG) {
                    val logInterceptor = HttpLoggingInterceptor()
                    logInterceptor.level = HttpLoggingInterceptor.Level.BODY
                    httpClient.addInterceptor(logInterceptor)
                }


                bussinessRetrofit =
                    Retrofit.Builder().baseUrl(context.getString(R.string.base_url))
                        .addConverterFactory(GsonConverterFactory.create(gson))
//                        .addCallAdapterFactory(CoroutineCallAdapterFactory())
                        .client(httpClient.build())
                        .build()
            }

            return bussinessRetrofit!!

        }
    }
    fun getAuthApi(): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }

    fun category(): CategoryApi? {
        return getUserRetrofit(baseContext).create(CategoryApi::class.java)
    }

    fun business(): BusinessApi? {
        return retrofit.create(BusinessApi::class.java)
    }

    fun userData(): ProfileApi? {
        return retrofit.create(ProfileApi::class.java)
    }

}