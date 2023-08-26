package com.bitcot.chamberofcommerce.models

open class BaseApiResponse {
    var status : Boolean?=null
    var code : String?=null
    var message : String?=null
    var error : String?=null
    var errorMessages : String?=null
}