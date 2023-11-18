package com.bitcot.chamberofcommerce.managers

import android.content.Context
import android.content.ContextWrapper
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.COCEnv
import com.bitcot.chamberofcommerce.managers.utils.ConnectivityInterceptor
import com.bitcot.chamberofcommerce.models.AddCategoryApiResponse
import com.bitcot.chamberofcommerce.models.BusinessListApiResponse
import com.bitcot.chamberofcommerce.models.BusinessTypeListApiResponse
import com.bitcot.chamberofcommerce.models.ChangePasswordApiResponse
import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.bitcot.chamberofcommerce.models.ForgotApiResponse
import com.bitcot.chamberofcommerce.models.GetUserApiResponse
import com.bitcot.chamberofcommerce.models.LoginApiResponse
import com.bitcot.chamberofcommerce.models.*
import com.bitcot.chamberofcommerce.repository.AuthApi
import com.bitcot.chamberofcommerce.repository.BusinessApi
import com.bitcot.chamberofcommerce.repository.CategoryApi
import com.bitcot.chamberofcommerce.repository.ContactUsApi
import com.bitcot.chamberofcommerce.repository.ProfileApi
import com.bitcot.chamberofcommerce.repository.UserApi
import com.google.gson.GsonBuilder
//import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class RetrofitManager(context: Context) : ContextWrapper(context) {

    companion object {
        private var INSTANCE: RetrofitManager? = null
        private var retrofit: Retrofit? = null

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
                    .header("Content-Type", "application/json")
                    .header("Authentication", "Bearer " + ChamberCommerceApp.getAuthToken(context))

                    .build()

                chain.proceed(request)
            }

            val httpClient: OkHttpClient.Builder =
                OkHttpClient.Builder().addInterceptor(interceptor)
                    .connectTimeout(30, TimeUnit.SECONDS) // Increase the connection timeout
                    .readTimeout(30, TimeUnit.SECONDS)    // Increase the read timeout
                    .writeTimeout(30, TimeUnit.SECONDS)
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
                .registerTypeAdapter(
                    ChangePasswordApiResponse::class.java,
                    ChangePasswordApiResponse.ChangePasswordApiDeserializer()
                )
                .registerTypeAdapter(
                    BusinessTypeListApiResponse::class.java,
                    BusinessTypeListApiResponse.BusinessTypeListDeserializer()
                )
                .registerTypeAdapter(
                    BusinessTypeListApiResponse::class.java,
                    BusinessTypeListApiResponse.BusinessTypeListDeserializer()
                )
                .registerTypeAdapter(
                    BusinessListApiResponse::class.java,
                    BusinessListApiResponse.BusinessListApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    CategoryListApiResponse::class.java,
                    CategoryListApiResponse.CategoryListDeserializer()
                )
                .registerTypeAdapter(
                    BusinessMarketingListApiResponse::class.java,
                    BusinessMarketingListApiResponse.BusinessMarketingListApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    CreateNewBusinessMarketingApiResponse::class.java,
                    CreateNewBusinessMarketingApiResponse.CreateNewBusinessMarketingDeserializer()
                )
                .registerTypeAdapter(
                    BusinessDetailsApiResponse::class.java,
                    BusinessDetailsApiResponse.getbusinessdetailDeserilaizer()
                )
                .registerTypeAdapter(
                    BusinessFavouriteApiResponse::class.java,
                    BusinessFavouriteApiResponse.BusinessFavApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    RateReviewApiResponse::class.java,
                    RateReviewApiResponse.RateReviewApiDeserializer()
                )
                .registerTypeAdapter(
                    BusinessInterestedApiResponse::class.java,
                    BusinessInterestedApiResponse.BusinessInterestedApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    MyBusinessApiResponse::class.java,
                    MyBusinessApiResponse.MyBusinessApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    MyEventApiResponse::class.java,
                    MyEventApiResponse.myeventListApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    MyOffersApiResponse::class.java,
                    MyOffersApiResponse.myOffersListApiResponseDeserializer()
                )
                .registerTypeAdapter(
                    ContactUsApiResponse::class.java,
                    ContactUsApiResponse.ContactUsApiDeserializer()
                )
                .registerTypeAdapter(
                    LogoutApiResponse::class.java,
                    LogoutApiResponse.LogoutApiDeserializer()
                ).registerTypeAdapter(
                    MemberBenefitsListApiResponse::class.java,
                    MemberBenefitsListApiResponse.MemberbenefitsListApiResponseDeserializer()
                ).registerTypeAdapter(
                    CreatePaymentPlanApiResponse::class.java,
                    CreatePaymentPlanApiResponse.CreatePaymentPlanApiResponseDeserializer()
                ).registerTypeAdapter(
                    AddCardApiResponse::class.java,
                    AddCardApiResponse.AddCardApiDeserializer()
                )
                .registerTypeAdapter(
                    PaymentMethodApiResponse::class.java,
                    PaymentMethodApiResponse.PaymentMethodApiDeserializer()
                )

                .create()

            retrofit = Retrofit.Builder()
                .baseUrl(context.getString(R.string.base_url))// + context.getString(R.string.url_version))
                .addConverterFactory(GsonConverterFactory.create(gson))
//                .addCallAdapterFactory(CoroutineCallAdapterFactory())
                .client(httpClient.build())
                .build()

        }

    }

    fun getAuthApi(): AuthApi {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(AuthApi::class.java)
    }

    fun category(): CategoryApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(CategoryApi::class.java)
    }

    fun business(): BusinessApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(BusinessApi::class.java)
    }

    fun userData(): ProfileApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(ProfileApi::class.java)
    }

    fun getBusinessList(): BusinessApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(BusinessApi::class.java)
    }

    fun addremoveFav(): BusinessApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(BusinessApi::class.java)
    }

    fun getRating(): BusinessApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(BusinessApi::class.java)
    }

    fun getEvents(): BusinessApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(BusinessApi::class.java)
    }

    fun getMyBusiness(): UserApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit!!.create(UserApi::class.java)
    }

    fun getContactDetails(): ContactUsApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit?.create(ContactUsApi::class.java)
    }
    fun getLogOutApi(): AuthApi? {
        if (retrofit == null) {
            initManager(applicationContext)
        }
        return retrofit?.create(AuthApi::class.java)
    }


}