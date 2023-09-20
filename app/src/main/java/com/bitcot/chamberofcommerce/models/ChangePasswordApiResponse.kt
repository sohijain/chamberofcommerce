package com.bitcot.chamberofcommerce.models

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class ChangePasswordApiResponse : BaseApiResponse() {
    class ChangePasswordApiDeserializer : JsonDeserializer<ChangePasswordApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): ChangePasswordApiResponse {
            val changepasswordApi = ChangePasswordApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                changepasswordApi.status = jsonObject.get("status").asBoolean
            }else{
                if (jsonObject.has("code")){
                    changepasswordApi.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("messages")){
                    changepasswordApi.messages = jsonObject.get("messages").asString
                }
            }
            return changepasswordApi
        }

    }
}