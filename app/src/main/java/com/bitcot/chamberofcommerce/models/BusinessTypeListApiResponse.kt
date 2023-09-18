package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class BusinessTypeListApiResponse : BaseApiResponse() {
    var BusinessTypeList: ArrayList<BusinessTypeListData> = ArrayList()
    var count: Int? = null

    class BusinessTypeListDeserializer : JsonDeserializer<BusinessTypeListApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): BusinessTypeListApiResponse? {
            val busniesstypelistApiResponse = BusinessTypeListApiResponse()
            val jsonObject = json!!.asJsonObject

            if (jsonObject.has("status") && jsonObject.get("status").asBoolean) {
                if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                    val bodyObject = jsonObject.getAsJsonObject("body")

                    if (bodyObject.has("businessTypeList") && bodyObject.get("businessTypeList").isJsonArray) {
                        val businessTypeList = bodyObject.getAsJsonArray("businessTypeList")
                        for (element in businessTypeList) {
                            val BusinessTypeListData = JsonUtils.parseJson<BusinessTypeListData>(element.toString())
                            busniesstypelistApiResponse.BusinessTypeList.add(BusinessTypeListData)
                        }
                    }

                    if (bodyObject.has("total")) {
                        busniesstypelistApiResponse.count = bodyObject.get("total").asInt
                    }
                }
            } else {
                if (jsonObject.has("code")) {
                    busniesstypelistApiResponse.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("messages")) {
                    busniesstypelistApiResponse.messages = jsonObject.get("messages").asString
                }
            }

            return busniesstypelistApiResponse
        }
    }
}
