package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.BusinessListingData
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class BusinessListApiResponse : BaseApiResponse() {
//    var businessList : BusinessListingData?= null
    var businessList : ArrayList<BusinessListingData> = ArrayList()

    class BusinessListApiResponseDeserializer : JsonDeserializer<BusinessListApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): BusinessListApiResponse? {

            val businessListApi = BusinessListApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status") && jsonObject.get("status").asBoolean) {
                if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                    val bodyObject = jsonObject.getAsJsonObject("body")

                    if (bodyObject.has("listing") && bodyObject.get("listing").isJsonArray) {
                        val businessListing = bodyObject.getAsJsonArray("listing")
                        for (element in businessListing) {
                            val businessListingData = JsonUtils.parseJson<BusinessListingData>(element.toString())
                            businessListApi.businessList.add(businessListingData)
                        }
                    }
                } else {
                    if (jsonObject.has("code")) {
                        businessListApi.code = jsonObject.get("code").asString
                    }
                    if (jsonObject.has("messages")) {
                        businessListApi.messages = jsonObject.get("messages").asString
                    }
                    if (jsonObject.has("error")) {
                        businessListApi.code = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        businessListApi.code = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        businessListApi.code = jsonObject.get("validationMessages").asString
                    }
                }
            }
            return businessListApi
        }

    }
}