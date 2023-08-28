package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class LoginApiResponse : BaseApiResponse(){
    var loginData :LoginData?= null
    var token : String?= null
    class LoginApiDeserializer : JsonDeserializer<LoginApiResponse>{
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): LoginApiResponse {
            val loginApi = LoginApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("body")) {
                if (jsonObject.get("body").isJsonObject){
                    val obj = jsonObject.get("body").asJsonObject
                    val gson = Gson()
                    loginApi.loginData = gson.fromJson(obj, LoginData::class.java)
                }
            }
            if(jsonObject.has("status")) {
                loginApi.status = jsonObject.get("status").asBoolean
                if (loginApi.status == true) {
                    if (jsonObject.has("access_token")) {
                        loginApi.token = jsonObject.get("access_token").asString
                    }
                }
            }
            else {
                if (jsonObject.has("code")) {
                    loginApi.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("message")) {
                    loginApi.message = jsonObject.get("message").asString
                }
                if (jsonObject.has("error")) {
                    loginApi.code = jsonObject.get("error").asString
                }
                if (jsonObject.has("errorMessages")) {
                    loginApi.code = jsonObject.get("errorMessages").asString
                }

            }
            return loginApi
        }

    }
}