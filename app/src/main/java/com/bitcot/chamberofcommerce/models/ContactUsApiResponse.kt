package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.ContactUsData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class ContactUsApiResponse : BaseApiResponse() {
    var contactUsData : ContactUsData?= null
    class ContactUsApiDeserializer : JsonDeserializer<ContactUsApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): ContactUsApiResponse {
            val contactUsApi = ContactUsApiResponse()
            val jsonObject = json?.asJsonObject
            if (jsonObject?.has("body") == true) {
                if (jsonObject.get("body").isJsonObject){
                    val obj = jsonObject.get("body").asJsonObject
                    val gson = Gson()
                    contactUsApi.contactUsData = gson.fromJson(obj, ContactUsData::class.java)
                }
            }
            if(jsonObject?.has("status") == true) {
                contactUsApi.status = jsonObject.get("status").asBoolean
            }
            else {
                if (jsonObject?.has("code") == true) {
                    contactUsApi.code = jsonObject.get("code").asString
                }
                if (jsonObject?.has("messages") == true) {
                    contactUsApi.messages = jsonObject.get("messages").asString
                }
                if (jsonObject?.has("error") == true) {
                    contactUsApi.code = jsonObject.get("error").asString
                }
                if (jsonObject?.has("errorMessages") == true) {
                    contactUsApi.code = jsonObject.get("errorMessages").asString
                }
                if (jsonObject?.has("validationMessages") == true) {
                    contactUsApi.code = jsonObject.get("validationMessages").asString
                }

            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                contactUsApi.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return contactUsApi
        }

    }
}
