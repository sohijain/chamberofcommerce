package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.GetUserApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProfileApi {

  @GET("user/{id}")
  suspend fun getUser(@Path("id")id: String) : Response<GetUserApiResponse>

  @PUT("user/{id}")
  suspend fun updateUser(@Path("id")id: String,@Body gsonObject: JsonObject) : Response<GetUserApiResponse>
}