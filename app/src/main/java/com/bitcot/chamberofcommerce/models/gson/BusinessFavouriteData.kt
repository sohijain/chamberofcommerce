package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class BusinessFavouriteData(
    @SerializedName("status"             ) var status             : Boolean? = null,
    @SerializedName("code"               ) var code               : Int?     = null,
    @SerializedName("messages"           ) var messages           : String?  = null,
    @SerializedName("body"               ) var body               : Favorite?    = Favorite(),
    @SerializedName("error"              ) var error              : String?  = null,
    @SerializedName("errorMessages"      ) var errorMessages      : String?  = null,
    @SerializedName("validationMessages" ) var validationMessages : String?  = null
)
