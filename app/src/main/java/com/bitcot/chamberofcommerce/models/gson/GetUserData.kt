package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
class GetUserData(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("role")
    var role: String? = null,
    @SerializedName("active")
    var active: String? = null,
    @SerializedName("created_at")
    var created_at: UpdatedAt? = null,
    @SerializedName("profile")
    var profile: String? = null,
    @SerializedName("last_name")
    var last_name: String? = null,
    @SerializedName("deleted_at")
    var deleted_at: String? = null,
    @SerializedName("is_deleted")
    var is_deleted: String? = null,
    @SerializedName("first_name")
    var first_name: String? = null,
    @SerializedName("email")
    var email: String? = null,
    @SerializedName("status")
    var status: String? = null,
    @SerializedName("access_token")
    var access_token: String? = null,
    @SerializedName("refresh_token")
    var refresh_token: String? = null,
    @SerializedName("updated_at")
    var updated_at: UpdatedAt? = null,
    @SerializedName("own_business")
    var ownBusiness: ArrayList<OwnBusiness>? = null,
    @SerializedName("subscription_active_plan") var subscriptionActivePlan: SubscriptionActivePlan? = SubscriptionActivePlan(),

    ) : Parcelable

@Parcelize
data class SubscriptionActivePlan(

    @SerializedName("plan_type") var planType: Int? = null,
    @SerializedName("status") var status: Int? = null,
    @SerializedName("created_at") var createdAt: String? = null,
    @SerializedName("membership_benefits_plan_id") var membershipBenefitsPlanId: String? = null,
    @SerializedName("current_period_start") var currentPeriodStart: String? = null,
    @SerializedName("current_period_end") var currentPeriodEnd: String? = null,
    @SerializedName("plan_details") var planDetails: PlanDetails? = PlanDetails()

) : Parcelable
