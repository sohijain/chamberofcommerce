package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.AddCategoryApiResponse
import com.bitcot.chamberofcommerce.models.BusinessTypeListApiResponse
import com.bitcot.chamberofcommerce.models.CategoryListApiResponse
import com.bitcot.chamberofcommerce.models.LoginApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface CategoryApi {

    @POST("category")
    suspend fun addCategory(@Body gsonObject: JsonObject) : Response<AddCategoryApiResponse>

    @GET("category?limit=1000")
    suspend fun getAllCategory(@Query("type")type : String?=null,
    ) : Response<CategoryListApiResponse>
}