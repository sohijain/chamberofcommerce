package com.bitcot.chamberofcommerce.repository


import com.google.gson.JsonObject
import kotlinx.coroutines.Deferred
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body gsonObject: JsonObject) : Response<ResponseBody>

}
