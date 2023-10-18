package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class PlanPointsDataList (
    @SerializedName("title")
    var title : String?=null,
    @SerializedName("order")
    var order : String?=null
)