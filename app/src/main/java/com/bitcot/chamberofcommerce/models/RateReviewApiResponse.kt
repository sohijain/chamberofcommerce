package com.bitcot.chamberofcommerce.models

import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class RateReviewApiResponse : BaseApiResponse() {
    class RateReviewApiDeserializer : JsonDeserializer<RateReviewApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): RateReviewApiResponse? {

            val rateReviewApi = RateReviewApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                rateReviewApi.status = jsonObject.get("status").asBoolean
                if (rateReviewApi.status == true) {
                    if (jsonObject.has("body")) {
                        if (jsonObject.get("body").isJsonObject) {
                            val obj = jsonObject.get("body").asJsonObject
                            val gson = Gson()



                        }
                    }
                }
            }
            return rateReviewApi
        }
    }
}