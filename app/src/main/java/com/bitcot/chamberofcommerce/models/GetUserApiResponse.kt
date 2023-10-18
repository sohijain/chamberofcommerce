package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class GetUserApiResponse : BaseApiResponse() {

    var getUserLiveData : GetUserData?=null

    class getUserDeserilaizer : JsonDeserializer<GetUserApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): GetUserApiResponse {
            val getResponse = GetUserApiResponse()
            val jsonObject = json!!.asJsonObject
            if(jsonObject.has("status")){
                getResponse.status = jsonObject.get("status").asBoolean
            }
            if(jsonObject.has("body")){
                val obj = jsonObject.get("body").asJsonObject
                getResponse.getUserLiveData = Gson().fromJson(obj, GetUserData::class.java)
            }
            if(jsonObject.has("code")){
                getResponse.code = jsonObject.get("code").asString
            }
            if(jsonObject.has("messages")){
                getResponse.messages = jsonObject.get("messages").asString
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                getResponse.auth = Gson().fromJson(obj, Auth::class.java)
            }

//            if(jsonObject.has("error")){
//                getResponse.error = jsonObject.get("error").asString
//            }
//            if(jsonObject.has("errorMessages")){
//                getResponse.errorMessages = jsonObject.get("errorMessages").asString
//            }
//            if(jsonObject.has("validationMessages")){
//                getResponse.validationMessages = jsonObject.get("validationMessages").asString
//            }
            return getResponse
        }

    }
}