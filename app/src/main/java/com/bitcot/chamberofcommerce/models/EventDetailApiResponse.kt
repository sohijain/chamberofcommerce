package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.EventDetailBody
import com.bitcot.chamberofcommerce.models.gson.EventDetailData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class EventDetailApiResponse :BaseApiResponse() {
    var geteventdetailLiveData : EventDetailBody?=null

    class EventDetailDeserializer : JsonDeserializer<EventDetailApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): EventDetailApiResponse {
            val getResponse = EventDetailApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                getResponse.status = jsonObject.get("status").asBoolean
            }
            if (jsonObject.has("body")) {
                val obj = jsonObject.get("body").asJsonObject
                getResponse.geteventdetailLiveData =
                    Gson().fromJson(obj, EventDetailBody::class.java)
            } else {

                if (jsonObject.has("error")) {
                    getResponse.error = jsonObject.get("error").asString
                }
                if (jsonObject.has("errorMessages")) {
                    getResponse.errorMessages = jsonObject.get("errorMessages").asString
                }
                if (jsonObject.has("validationMessages")) {
                    getResponse.validationMessages =
                        jsonObject.get("validationMessages").asString
                }
                if (jsonObject.has("code")) {
                    getResponse.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("messages")) {
                    getResponse.messages = jsonObject.get("messages").asString
                }


            }
            return getResponse
        }

    }
    }
