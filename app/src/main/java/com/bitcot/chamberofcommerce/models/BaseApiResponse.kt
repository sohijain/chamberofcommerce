package com.bitcot.chamberofcommerce.models

import com.google.gson.annotations.SerializedName

open class BaseApiResponse {
    var status : Boolean?=null
    var code : String?=null
    var messages : String?=null
    var error : String?=null
    var errorMessages : String?=null
    var validationMessages : String?=null
    var auth               : Auth?    = Auth()

}
data class Auth (

    @SerializedName("code"       ) var code      : Int?    = null,
    @SerializedName("messages"   ) var messages  : String? = null,
    @SerializedName("error_code" ) var errorCode : String? = null,
    @SerializedName("error"      ) var error     : Error?  = Error(),
    @SerializedName("token"      ) var token     : String? = null

)
