package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class BusinessMarketingListApiResponse : BaseApiResponse() {
    var businessList: ArrayList<BusinessMarketingListData> = ArrayList()
    var total: Int? = null

    class BusinessMarketingListApiResponseDeserializer :
        JsonDeserializer<BusinessMarketingListApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): BusinessMarketingListApiResponse? {

            val businessListApi = BusinessMarketingListApiResponse()
            val jsonObject = json?.asJsonObject
            if (jsonObject?.has("status") == true) {
                businessListApi.status = jsonObject.get("status").asBoolean
                if (businessListApi.status == true) {
                    if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                        val bodyObject = jsonObject.getAsJsonObject("body")
                        if (bodyObject.has("listing") && bodyObject.get("listing").isJsonArray) {
                            val obj = bodyObject.get("listing").asJsonArray
                            for (i in obj) {
                                val businessList: BusinessMarketingListData =
                                    JsonUtils.parseJson<BusinessMarketingListData>(i.toString())
                                businessListApi.businessList.add(businessList)
                            }
                        }
                        if (bodyObject.has("total")) {
                            businessListApi.total = bodyObject.get("total").asInt
                        }

                    }
                } else {
                    if (jsonObject.has("error")) {
                        businessListApi.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        businessListApi.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        businessListApi.validationMessages =
                            jsonObject.get("validationMessages").asString
                    }
                }
            }

            if (jsonObject?.has("code") == true) {
                businessListApi.code = jsonObject.get("code").asString
            }

            if (jsonObject?.has("messages") == true) {
                businessListApi.messages = jsonObject.get("messages").asString
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                businessListApi.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return businessListApi
        }

    }
}