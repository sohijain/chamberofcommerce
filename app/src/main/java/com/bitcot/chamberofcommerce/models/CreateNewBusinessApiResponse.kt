package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class CreateNewBusinessApiResponse : BaseApiResponse() {
    var createNewBusinessData: CreateNewBusinessData? = null

    class CreateNewBusinessDeserializer : JsonDeserializer<CreateNewBusinessApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): CreateNewBusinessApiResponse {
            val createNewBusinessApi = CreateNewBusinessApiResponse()
            val jsonObject = json?.asJsonObject
            if (jsonObject?.has("status") == true) {
                createNewBusinessApi.status = jsonObject.get("status").asBoolean
                if (jsonObject!!.has("body")) {
                    val obj = jsonObject.get("body").asJsonObject
                    createNewBusinessApi.createNewBusinessData =
                        Gson().fromJson(obj, CreateNewBusinessData::class.java)
                }

            } else {
                if (jsonObject?.has("error") == true && jsonObject.get("error") != null) {
                    createNewBusinessApi.error = jsonObject.get("error").asString
                }
                if (jsonObject?.has("errorMessages") == true && jsonObject.get("errorMessages") != null) {
                    createNewBusinessApi.errorMessages = jsonObject.get("errorMessages").asString
                }
                if (jsonObject?.has("validationMessages") == true && jsonObject.get("validationMessages") != null) {
                    createNewBusinessApi.messages = jsonObject.get("validationMessages").asString
                }
            }
            if (jsonObject!!.has("code") == true) {
                createNewBusinessApi.code = jsonObject.get("code").asString
            }
            if (jsonObject?.has("message") == true) {
                createNewBusinessApi.messages = jsonObject.get("message").asString
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                createNewBusinessApi.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return createNewBusinessApi
        }
    }
}