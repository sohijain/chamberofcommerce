package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.bitcot.chamberofcommerce.models.MyBusinessApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET

interface UserApi {
   @GET("user/business/my-activity")
   suspend fun getMyBusiness() : Response<MyBusinessApiResponse>
}