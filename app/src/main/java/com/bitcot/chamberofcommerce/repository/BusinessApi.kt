package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.BusinessFavouriteApiResponse
import com.bitcot.chamberofcommerce.models.BusinessListApiResponse
import com.bitcot.chamberofcommerce.models.BusinessTypeListApiResponse
import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.bitcot.chamberofcommerce.models.RateReviewApiResponse
import com.google.gson.JsonObject
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface BusinessApi {

    @POST("business")
    suspend fun createnewBusiness(@Body gsonObject: JsonObject) : Response<CreateNewBusinessApiResponse>

    @GET("businessType?limit=100")
    suspend fun getBusinessTypeList() : Response<BusinessTypeListApiResponse>

    @GET("business?limit=100&offset=1&portfolio=1&category=1&operating_hour=1&reviews=1&social_media=1")
    suspend fun getBusinessListing(): Response<BusinessListApiResponse>

    @GET("business/DLtmJhw5xVDh8qby0oj7/favorite")
    suspend fun addremoveFavorite(@Body gsonObject: JsonObject) : Response<BusinessFavouriteApiResponse>

    @PUT("business/{business_id}/review")
    suspend fun getRating() : Response<RateReviewApiResponse>

}