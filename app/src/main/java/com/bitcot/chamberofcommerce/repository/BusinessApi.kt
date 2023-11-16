package com.bitcot.chamberofcommerce.repository

import com.bitcot.chamberofcommerce.models.BusinessDetailsApiResponse
import com.bitcot.chamberofcommerce.models.BusinessFavouriteApiResponse
import com.bitcot.chamberofcommerce.models.BusinessInterestedApiResponse
import com.bitcot.chamberofcommerce.models.BusinessListApiResponse
import com.bitcot.chamberofcommerce.models.BusinessMarketingListApiResponse
import com.bitcot.chamberofcommerce.models.BusinessTypeListApiResponse
import com.bitcot.chamberofcommerce.models.CreateNewBusinessApiResponse
import com.bitcot.chamberofcommerce.models.CreateNewBusinessMarketingApiResponse
import com.bitcot.chamberofcommerce.models.MemberBenefitsListApiResponse
import com.bitcot.chamberofcommerce.models.RateReviewApiResponse
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.PUT
import retrofit2.http.Query
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

interface BusinessApi {

    @POST("business")
    suspend fun createnewBusiness(@Body gsonObject: JsonObject) : Response<CreateNewBusinessApiResponse>

    @GET("businessType?limit=100")
    suspend fun getBusinessTypeList() : Response<BusinessTypeListApiResponse>

    @GET("business?portfolio=1&category=1&operating_hour=1&reviews=1&social_media=1")
    suspend fun getBusinessListing(
        @Query("filter_sort_by_name")filter_sort_by_name : String,
        @Query("filter_by_categories")filter_by_categories : String,
        @Query("is_favorite")is_fav : String,
        @Query("offset") offset : Int,
        @Query("limit") limit : Int
    ): Response<BusinessListApiResponse>

    @GET("business?limit=10&offset=0")
    suspend fun searchfavbusiness(
        @Query("is_favorite")is_fav : String,
        @Query("filter_by_search_text")filter_by_search_text : String,
    ): Response<BusinessListApiResponse>


    @GET("business?limit=10&offset=0")
    suspend fun searchbusiness(
        @Query("filter_by_search_text")filter_by_search_text : String,
    ): Response<BusinessListApiResponse>

    @GET("business?limit=20&offset=0&portfolio=1&category=1&operating_hour=1&reviews=1&social_media=1")
    suspend fun featuredbusiness(
        @Query("is_featured")is_featured : String,
    ): Response<BusinessListApiResponse>

    @GET("business-marketing")
    suspend fun getBusinessMarketingListApi(
        @Query("limit") limit: Int,
        @Query("offset") offset: String,
        @Query("event_type") eventType: Int,
        @Query("filter_by_category") filter_by_category: String? = null,
        @Query("filter_by_start_date")filter_by_start_date: String? = null,
        @Query("filter_by_end_date")filter_by_end_date: String?,
        @Query("filter_by_date_status")filterByDateStatus: String?): Response<BusinessMarketingListApiResponse>

    @GET("business-marketing")
    suspend fun getofferfeaturedListApi(@Query("limit") limit : Int,@Query("is_featured") isFeatured : Int,@Query("event_type") eventType : Int,@Query("filter_by_category") filter_by_category : String?=null,): Response<BusinessMarketingListApiResponse>

    @GET("business-marketing?limit=1000&offset=0")
    suspend fun searchoffer(@Query("event_type") eventType : Int,@Query("filter_by_search_text") seachText : String): Response<BusinessMarketingListApiResponse>

    /** For both Events & Offers */
    @POST("business-marketing")
    suspend fun createBusinessMarketingApi(@Body jsonObject: JsonObject): Response<CreateNewBusinessMarketingApiResponse>
    @PUT("business/{business_id}/review")
    suspend fun getRating(@Path("business_id") businessId: String,@Body gsonObject: JsonObject): Response<RateReviewApiResponse>

    @GET("business/{id}?portfolio=1&category=1&operating_hour=1&reviews=1&social_media=1")
    suspend fun getBusinessDetails(@Path("id")id: String) : Response<BusinessDetailsApiResponse>

    @PUT("business/{business_id}/favorite")
    suspend fun addRemoveFavorite(@Path("business_id") businessId : String, @Body gsonObject: JsonObject) : Response<BusinessFavouriteApiResponse>

    @PUT("business/{id}")
    suspend fun editbusiness(@Path("id") id : String, @Body gsonObject: JsonObject) : Response<CreateNewBusinessApiResponse>

    @PUT("business-marketing/{id}/interested")
    suspend fun addinterested(@Path("id")id: String, @Body gsonObject: JsonObject) : Response<BusinessInterestedApiResponse>

    @GET("membership/benefits-plan?limit=1000")
    suspend fun getmembershipbenefits(): Response<MemberBenefitsListApiResponse>

    @POST("user/stripe/create-payment-plan")
    suspend fun createPaymentPlan(@Body gsonObject: JsonObject): Response<MemberBenefitsListApiResponse>


}