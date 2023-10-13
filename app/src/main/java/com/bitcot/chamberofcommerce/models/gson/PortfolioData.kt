package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class PortfolioData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("url")
    var url: String?= null,
    @SerializedName("order")
    var order: String?= null,
    @SerializedName("type")
    var type: String?= null
)