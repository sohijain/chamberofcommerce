package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.Favorite
import com.bitcot.chamberofcommerce.models.gson.RateReview
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class RateReviewApiResponse : BaseApiResponse() {
    var review: RateReview? = null
    var totalReviews: Int? = null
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
                            rateReviewApi.review = gson.fromJson(obj, RateReview::class.java)

                            if (jsonObject.has("total_reviews")) {
                                rateReviewApi.totalReviews = jsonObject.get("total_reviews").asInt
                            }

                        }
                    }
                }
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                rateReviewApi.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return rateReviewApi
        }
    }
}