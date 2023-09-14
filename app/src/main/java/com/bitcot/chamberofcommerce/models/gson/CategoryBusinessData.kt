package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class CategoryBusinessData (
    @SerializedName("id")
    var id: String? = null,
    @SerializedName("name")
    var name: String?= null
)