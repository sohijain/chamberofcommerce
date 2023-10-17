package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class MemberBenefitsDataList (
    @SerializedName("_id")
    var _id : String?=null,
    @SerializedName("offers")
    var offers : String?=null,
    @SerializedName("plan_type")
    var plan_type : String?=null,
    @SerializedName("plan_payment_type")
    var plan_payment_type : String?=null,
    @SerializedName("business")
    var business : String?=null,
    @SerializedName("description")
    var description : String?=null,
    @SerializedName("title")
    var title : String?=null,
    @SerializedName("plan_points")
    var plan_points : ArrayList<PlanPointsDataList>,
    @SerializedName("stripe_product_price_id")
    var stripe_product_price_id : String?=null,
    @SerializedName("price")
    var price : String?=null,
    @SerializedName("name")
    var name : String?=null,
    @SerializedName("events")
    var events : String?=null
)