package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class OwnBusinessData(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("active")
    var active: Int? = null,
    @SerializedName("status")
    var status: Int? = null
)