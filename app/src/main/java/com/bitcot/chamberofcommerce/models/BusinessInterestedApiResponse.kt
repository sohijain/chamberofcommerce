package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.Favorite
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class BusinessInterestedApiResponse : BaseApiResponse() {
    var isfav: Favorite? = null


    class BusinessInterestedApiResponseDeserializer : JsonDeserializer<BusinessInterestedApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): BusinessInterestedApiResponse? {

            val businessinterestedApi = BusinessInterestedApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                businessinterestedApi.status = jsonObject.get("status").asBoolean
                if (businessinterestedApi.status == true) {
                    if (jsonObject.has("body")) {
                        if (jsonObject.get("body").isJsonObject) {
                            val obj = jsonObject.get("body").asJsonObject
                            val gson = Gson()
                            businessinterestedApi.isfav = gson.fromJson(obj, Favorite::class.java)

                        }
                    }
                }
                else {
                    if (jsonObject.has("error")) {
                        businessinterestedApi.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        businessinterestedApi.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        businessinterestedApi.validationMessages =
                            jsonObject.get("validationMessages").asString
                    }
                }
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                businessinterestedApi.auth = Gson().fromJson(obj, Auth::class.java)
            }



            return businessinterestedApi
        }
    }
}

