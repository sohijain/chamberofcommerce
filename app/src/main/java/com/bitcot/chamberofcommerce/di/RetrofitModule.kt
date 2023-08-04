package com.bitcot.chamberofcommerce.di

import android.content.Context
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.COCEnv
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.utils.ConnectivityInterceptor
import com.bitcot.chamberofcommerce.repository.AuthApi
import com.google.gson.GsonBuilder

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {


    @Provides
    @Singleton
    fun retrofitManager(@ApplicationContext context: Context): Retrofit {
        val INSTANCE = RetrofitManager(context)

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
            .create()

        return Retrofit.Builder()
            .baseUrl(context.getString(R.string.base_url))// + context.getString(R.string.url_version))
            .addConverterFactory(GsonConverterFactory.create(gson))
//            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .client(httpClient.build())
            .build()
    }


    @Provides
    fun provideAnalyticService(retrofit: Retrofit): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }


}