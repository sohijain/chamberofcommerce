package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.Favorite
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class BusinessFavouriteApiResponse : BaseApiResponse() {
    var isfav: Favorite? = null
    var totalFavorite: Int? = null


    class BusinessFavApiResponseDeserializer : JsonDeserializer<BusinessFavouriteApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): BusinessFavouriteApiResponse? {

            val businessfavApi = BusinessFavouriteApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                businessfavApi.status = jsonObject.get("status").asBoolean
                if (businessfavApi.status == true) {
                    if (jsonObject.has("body")) {
                        if (jsonObject.get("body").isJsonObject) {
                            val obj = jsonObject.get("body").asJsonObject
                            val gson = Gson()
                            businessfavApi.isfav = gson.fromJson(obj, Favorite::class.java)

                        }
                    }
                }
                else {
                    if (jsonObject.has("error")) {
                        businessfavApi.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        businessfavApi.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        businessfavApi.validationMessages =
                            jsonObject.get("validationMessages").asString
                    }
                }
            }

            if (jsonObject.has("total_favorites")) {
                businessfavApi.totalFavorite = jsonObject.get("total_favorites").asInt
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                businessfavApi.auth = Gson().fromJson(obj, Auth::class.java)
            }



            return businessfavApi
        }
    }
}

