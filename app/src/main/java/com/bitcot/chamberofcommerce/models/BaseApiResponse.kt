package com.bitcot.chamberofcommerce.models

open class BaseApiResponse {
    var status : Boolean?=null
    var code : String?=null
    var messages : String?=null
    var error : String?=null
    var errorMessages : String?=null
    var validationMessages : String?=null
}