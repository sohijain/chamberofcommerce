package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class ChangePasswordApiResponse : BaseApiResponse() {
    var loginData : LoginData?= null
    var token : String?= null
    class ChangePasswordApiDeserializer : JsonDeserializer<ChangePasswordApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): ChangePasswordApiResponse {
            val changePasswordApi = ChangePasswordApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("body")) {
                if (jsonObject.get("body").isJsonObject){
                    val obj = jsonObject.get("body").asJsonObject
                    val gson = Gson()
                    changePasswordApi.loginData = gson.fromJson(obj, LoginData::class.java)
                }
            }
            if(jsonObject.has("status")) {
                changePasswordApi.status = jsonObject.get("status").asBoolean
                if (changePasswordApi.status == true) {
                    if (jsonObject.has("access_token")) {
                        changePasswordApi.token = jsonObject.get("access_token").asString
                    }
                }
            }

            if (jsonObject.has("code")) {
                changePasswordApi.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("message")) {
                changePasswordApi.messages = jsonObject.get("message").asString
            }
            /* if (jsonObject.has("error")) {
                 loginApi.code = jsonObject.get("error").asString
             }
             if (jsonObject.has("errorMessages")) {
                 loginApi.code = jsonObject.get("errorMessages").asString
             }*/

            return changePasswordApi

        }

    }
}