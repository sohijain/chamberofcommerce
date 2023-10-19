package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessMarketingData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class CreateNewBusinessMarketingApiResponse : BaseApiResponse() {

    var createNewBusinessMarketingData: CreateNewBusinessMarketingData? = null

    class CreateNewBusinessMarketingDeserializer : JsonDeserializer<CreateNewBusinessMarketingApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): CreateNewBusinessMarketingApiResponse {
            val createNewBusinessApi = CreateNewBusinessMarketingApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                createNewBusinessApi.status = jsonObject.get("status").asBoolean
            }
            if (jsonObject.has("body")) {
                val obj = jsonObject.get("body").asJsonObject
                createNewBusinessApi.createNewBusinessMarketingData = Gson().fromJson(obj, CreateNewBusinessMarketingData::class.java)
            }
            if (jsonObject.has("code")) {
                createNewBusinessApi.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("message")) {
                createNewBusinessApi.messages = jsonObject.get("message").asString
            }
            val bodyJsonObject = jsonObject.get("body").asJsonObject
            if (bodyJsonObject.has("error") && bodyJsonObject.get("error") != null) {
                createNewBusinessApi.error = bodyJsonObject.get("error").asString
            }
            if (bodyJsonObject.has("errorMessages") && bodyJsonObject.get("errorMessages") != null) {
                createNewBusinessApi.errorMessages = bodyJsonObject.get("errorMessages").asString
            }
            if (bodyJsonObject.has("validationMessages") && bodyJsonObject.get("validationMessages") != null) {
                createNewBusinessApi.messages = bodyJsonObject.get("validationMessages").asString
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                createNewBusinessApi.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return createNewBusinessApi
        }
    }
}