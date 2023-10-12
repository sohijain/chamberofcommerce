package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.GetUserApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface ProfileApi {

    @GET("user/{id}")
    suspend fun getUser(@Path("id") id: String): Response<GetUserApiResponse>

    @PUT("auth/user/update-profile/{id}")
    suspend fun updateUser(
        @Path("id") id: String,
        @Body gsonObject: JsonObject
    ): Response<GetUserApiResponse>
}