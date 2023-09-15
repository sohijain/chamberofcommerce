package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class CreateNewBusinessApiResponse : BaseApiResponse(){
    var createNewBusinessData : CreateNewBusinessData?=null
    class CreateNewBusinessDeserializer : JsonDeserializer<CreateNewBusinessApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): CreateNewBusinessApiResponse {
            val createNewBusinessApi = CreateNewBusinessApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")){
                createNewBusinessApi.status = jsonObject.get("status").asBoolean
            }
            if (jsonObject.has("body")){
                val obj = jsonObject.get("body").asJsonObject
                createNewBusinessApi.createNewBusinessData = Gson().fromJson(obj,CreateNewBusinessData::class.java)
            }
            if (jsonObject.has("code")){
                createNewBusinessApi.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("message")){
                createNewBusinessApi.messages = jsonObject.get("message").asString
            }
            if (jsonObject.has("error")){
                createNewBusinessApi.error = jsonObject.get("error").asString
            }
            if (jsonObject.has("errorMessages")){
                createNewBusinessApi.errorMessages = jsonObject.get("errorMessages").asString
            }
            if (jsonObject.has("validationMessages")){
                createNewBusinessApi.messages = jsonObject.get("validationMessages").asString
            }
            return createNewBusinessApi
        }
    }
}