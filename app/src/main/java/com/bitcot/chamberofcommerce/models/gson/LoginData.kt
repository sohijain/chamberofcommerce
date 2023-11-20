package com.bitcot.chamberofcommerce.models.gson


import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class LoginData(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("first_name")
    var first_name: String? = null,
    @SerializedName("last_name")
    var last_name: String? = null,
    @SerializedName("email")
    var email: String? = null,
    @SerializedName("role")
    var role: String? = null,
    @SerializedName("profile")
    var profile: String? = null,
    @SerializedName("active")
    var active: String? = null,
    @SerializedName("status")
    var status: String? = null,
    @SerializedName("access_token")
    var access_token: String? = null,
    @SerializedName("own_business")
    var ownBusiness: ArrayList<OwnBusiness>? = null,
    @SerializedName("subscription_active_plan") var subscriptionActivePlan: SubscriptionActivePlan? = SubscriptionActivePlan(),

) : Parcelable

@Parcelize
data class OwnBusiness(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("is_featured")
    var is_featured: Int? = null,
    @SerializedName("total_reviews")
    var total_reviews: Int? = null,
    @SerializedName("active")
    var active: Int? = null,
    @SerializedName("status")
    var status: Int? = null,
    @SerializedName("average_rating")
    var average_rating: Float? = null,
) : Parcelable