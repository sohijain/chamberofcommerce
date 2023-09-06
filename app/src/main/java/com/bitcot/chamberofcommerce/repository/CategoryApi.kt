package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.AddCategoryApiResponse
import com.bitcot.chamberofcommerce.models.LoginApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface CategoryApi {

    @POST("category")
    suspend fun addCategory(@Body gsonObject: JsonObject) : Response<AddCategoryApiResponse>
}