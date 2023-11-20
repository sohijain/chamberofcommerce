package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class AddCardData(
    @SerializedName("body")
    var body: String? = null
)
