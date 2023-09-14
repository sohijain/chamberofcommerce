package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class SocialMediaLinkData (
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("url")
    var url: String?= null,
    @SerializedName("order")
    var order: String?= null
)