package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class LogOutData (
    @SerializedName("code"       ) var code      : Int?    = null,
    @SerializedName("messages"   ) var messages  : String? = null,
    @SerializedName("error_code" ) var errorCode : String? = null,
    @SerializedName("error"      ) var error     : Error?  = Error()
)
