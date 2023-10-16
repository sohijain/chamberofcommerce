package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.LogOutData
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class LogoutApiResponse : BaseApiResponse() {
    var logOutData : LogOutData? = null
    class LogoutApiDeserializer : JsonDeserializer<LogoutApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): LogoutApiResponse {
            val logOutApi = LogoutApiResponse()
            val jsonObject = json?.asJsonObject
            if (jsonObject?.has("status") == true) {
                logOutApi.status = jsonObject.get("status").asBoolean
            }else{
                if (jsonObject?.has("code") == true){
                    logOutApi.code = jsonObject.get("code").asString
                }
                if (jsonObject?.has("messages") == true){
                    logOutApi.messages = jsonObject.get("messages").asString
                }
            }
            return logOutApi
        }

    }
}