package com.bitcot.chamberofcommerce.models

//import com.bitcot.chamberofcommerce.models.gson.BusinessListingData
//import com.bitcot.chamberofcommerce.models.gson.CategoryData
//import com.google.gson.Gson
//import com.google.gson.JsonDeserializationContext
//import com.google.gson.JsonDeserializer
//import com.google.gson.JsonElement
//import java.lang.reflect.Type
//
//class BusinessListApiResponse : BaseApiResponse() {
//    var addBusinessList : BusinessListingData?= null
//}
//    class BusinessListApiResponseDeserializer : JsonDeserializer<BusinessListApiResponse> {
//        override fun deserialize(
//            json: JsonElement?,
//            typeOfT: Type?,
//            context: JsonDeserializationContext?
//        ): BusinessListApiResponse? {
//
//            val BusinessListApi = BusinessListApiResponse()
//            val jsonObject = json!!.asJsonObject
//            if (jsonObject.has("body")) {
//                if (jsonObject.get("body").isJsonObject) {
//                    val obj = jsonObject.get("body").asJsonObject
//                    val gson = Gson()
//                    BusinessListApi.addBusinessList =
//                        gson.fromJson(obj, BusinessListingData::class.java)
//                }
//                else {
//                    if (jsonObject.has("code")) {
//                        BusinessListApi.code = jsonObject.get("code").asString
//                    }
//                    if (jsonObject.has("messages")) {
//                        BusinessListApi.message = jsonObject.get("messages").asString
//                    }
//                    if (jsonObject.has("error")) {
//                        BusinessListApi.code = jsonObject.get("error").asString
//                    }
//                    if (jsonObject.has("errorMessages")) {
//                        BusinessListApi.code = jsonObject.get("errorMessages").asString
//                    }
//                    if (jsonObject.has("validationMessages")) {
//                        BusinessListApi.code = jsonObject.get("validationMessages").asString
//                    }
//                }
//        }
//            return BusinessListApi
//    }
//
//}