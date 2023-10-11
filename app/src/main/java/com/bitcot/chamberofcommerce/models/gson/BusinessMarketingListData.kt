package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
@Parcelize
class BusinessMarketingListData(
    @SerializedName("_id")
    var id: String? = null,
    @SerializedName("title")
    var title: String? = null,
    @SerializedName("description")
    var description: String? = null,
    @SerializedName("start_date")
    var startDate: String? = null,
    @SerializedName("end_date")
    var endDate: String? = null,
    @SerializedName("deleted_at")
    var deletedAt: String? = null,
    @SerializedName("promocode")
    var promoCode: String? = null,
    @SerializedName("user_id")
    var userId: String? = null,
    @SerializedName("terms_and_conditions")
    var termsAndConditions: String? = null,
    @SerializedName("business_id")
    var businessId: String? = null,
    @SerializedName("address")
    var address: String? = null,
    @SerializedName("category_name")
    var category : String? = null,
    @SerializedName("time")
    var time : String? = null,
    @SerializedName("image")
    var image : String? = null,
    @SerializedName("status")
    var status : String? = null,
//    @SerializedName("business_name")
//    var businessName : String?= null,
     @SerializedName("business_name")
    var business_name : String? = null,
    @SerializedName("total_interested")
    var total_interested : String? = null,
//    @SerializedName("created_at")
//    var created_at : CreatedAt? = null,
    ) : Parcelable