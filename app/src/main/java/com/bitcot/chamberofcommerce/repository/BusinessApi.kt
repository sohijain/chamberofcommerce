package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.AddCategoryApiResponse
import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface BusinessApi {

    @POST("business")
    suspend fun createnewBusiness(@Body gsonObject: JsonObject) : Response<CreateNewBusinessApiResponse>
}