package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.bitcot.chamberofcommerce.models.MyBusinessApiResponse
import com.bitcot.chamberofcommerce.models.MyEventApiResponse
import com.bitcot.chamberofcommerce.models.MyOffersApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET

interface UserApi {
    @GET("user/business/my-activity")
    suspend fun getMyBusiness() : Response<MyBusinessApiResponse>

    @GET("user/business/my-activity")
    suspend fun getMyevent() : Response<MyEventApiResponse>

    @GET("user/business/my-activity")
    suspend fun getMyoffer() : Response<MyOffersApiResponse>
}