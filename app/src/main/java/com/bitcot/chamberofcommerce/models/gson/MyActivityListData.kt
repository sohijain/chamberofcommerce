package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class MyActivityListData(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("end_date")
    var end_date: String? = null,
    @SerializedName("category_name")
    var category_name: String? = null,
    @SerializedName("created_at")
    var created_at: CreatedAt? = null,
    @SerializedName("description")
    var description: String? = null,
    @SerializedName("title")
    var title: String? = null,
    @SerializedName("is_deleted")
    var is_deleted: Int? = null,
    @SerializedName("event_type")
    var event_type: Int? = null,
    @SerializedName("start_date")
    var start_date: String? = null,
    @SerializedName("image")
    var image: String? = null,
    @SerializedName("business_name")
    var business_name: String? = null,
    @SerializedName("active")
    var active: Int? = null,
    @SerializedName("promocode")
    var promocode: String? = null,
    @SerializedName("average_rating")
    var average_rating: Float? = null,
    @SerializedName("terms_and_conditions")
    var terms_and_conditions: String? = null,
    @SerializedName("is_expired")
    var is_expired: Int? = null,
    @SerializedName("user_id")
    var user_id: String? = null,
    @SerializedName("company_name")
    var company_name: String? = null,
    @SerializedName("business_id")
    var business_id: String? = null,
    @SerializedName("status")
    var status: Int? = null,
    @SerializedName("_status")
    var _status: String? = null,
    @SerializedName("review")
    var review: ArrayList<Review>,
) : Parcelable