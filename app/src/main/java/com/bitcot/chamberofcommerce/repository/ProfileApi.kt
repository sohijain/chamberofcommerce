package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.BaseApiResponse
import com.bitcot.chamberofcommerce.models.GetUserApiResponse
import com.google.android.gms.common.internal.safeparcel.SafeParcelable.Param
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface ProfileApi {

  @GET("user/{id}")
  suspend fun getUser(@Path("id")id: String) : Response<GetUserApiResponse>

  @POST("user/generate_access_token")
  suspend fun generateToken(@Field("token") token: String) : Response<GetUserApiResponse>

  @PUT("user/{id}")
  suspend fun updateUser(@Path("id")id: String,@Body gsonObject: JsonObject) : Response<GetUserApiResponse>
}