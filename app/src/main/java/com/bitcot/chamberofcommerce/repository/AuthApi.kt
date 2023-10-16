package com.bitcot.chamberofcommerce.repository


import com.bitcot.chamberofcommerce.models.ChangePasswordApiResponse
import com.bitcot.chamberofcommerce.models.ForgotApiResponse
import com.bitcot.chamberofcommerce.models.GetUserApiResponse
import com.bitcot.chamberofcommerce.models.LoginApiResponse
import com.bitcot.chamberofcommerce.models.LogoutApiResponse
import com.google.gson.JsonObject
import kotlinx.coroutines.Deferred
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {
    @POST("auth/user/login")
    suspend fun login(@Body gsonObject: JsonObject) : Response<LoginApiResponse>

    @POST("auth/user/register")
    suspend fun register(@Body gsonObject: JsonObject) : Response<LoginApiResponse>

    @POST("auth/user/forgot-password")
    suspend fun forgotpassword(@Body gsonObject: JsonObject): Response<ForgotApiResponse>

    @POST("auth/user/change-password")
    suspend fun changepassword(@Body gsonObject: JsonObject): Response<ChangePasswordApiResponse>

    @POST("auth/user/generate-access-token")
    suspend fun generateToken(@Body gsonObject: JsonObject): Response<GetUserApiResponse>

    @POST("auth/user/logout")
    suspend fun logout(): Response<LogoutApiResponse>

}
