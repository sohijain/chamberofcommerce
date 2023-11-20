package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.AddCardData
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.ContactUsData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import org.json.JSONObject
import java.lang.reflect.Type

class AddCardApiResponse : BaseApiResponse() {
    var addCardData : AddCardData?= null
    class AddCardApiDeserializer : JsonDeserializer<AddCardApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): AddCardApiResponse {
            val addCardApiResponse = AddCardApiResponse()
            val jsonObject = json?.asJsonObject
            if (jsonObject?.has("body") == true) {
                if (jsonObject.get("body").asString!=null){
                    val paymentMethod = jsonObject.get("body").asString
                    val pmObject = JsonObject()
                    pmObject.addProperty("body",paymentMethod)
                    val gson = Gson()
                    addCardApiResponse.addCardData = gson.fromJson(pmObject, AddCardData::class.java)
                }
            }
            if(jsonObject?.has("status") == true) {
                addCardApiResponse.status = jsonObject.get("status").asBoolean
            }
            else {
                if (jsonObject?.has("code") == true) {
                    addCardApiResponse.code = jsonObject.get("code").asString
                }
                if (jsonObject?.has("messages") == true) {
                    addCardApiResponse.messages = jsonObject.get("messages").asString
                }
                if (jsonObject?.has("error") == true) {
                    addCardApiResponse.code = jsonObject.get("error").asString
                }
                if (jsonObject?.has("errorMessages") == true) {
                    addCardApiResponse.code = jsonObject.get("errorMessages").asString
                }
                if (jsonObject?.has("validationMessages") == true) {
                    addCardApiResponse.code = jsonObject.get("validationMessages").asString
                }

            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                addCardApiResponse.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return addCardApiResponse
        }

    }
}
