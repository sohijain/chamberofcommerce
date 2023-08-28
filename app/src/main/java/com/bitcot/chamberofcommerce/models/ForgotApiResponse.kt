package com.bitcot.chamberofcommerce.models

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class ForgotApiResponse : BaseApiResponse() {
    class ForgotApiDeserializer : JsonDeserializer<ForgotApiResponse>{
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): ForgotApiResponse {
            val forgotApi = ForgotApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                forgotApi.status = jsonObject.get("status").asBoolean
            }else{
                if (jsonObject.has("code")){
                    forgotApi.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("message")){
                    forgotApi.message = jsonObject.get("message").asString
                }
                if (jsonObject.has("error")) {
                    forgotApi.code = jsonObject.get("error").asString
                }
                if (jsonObject.has("errorMessages")) {
                    forgotApi.code = jsonObject.get("errorMessages").asString
                }

            }
            return forgotApi
        }

    }
}