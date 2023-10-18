package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class CategoryListApiResponse : BaseApiResponse() {
    var categoryList: ArrayList<CategoryListData> = ArrayList()
    var count: Int? = null

    class CategoryListDeserializer : JsonDeserializer<CategoryListApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): CategoryListApiResponse? {
            val categorylistApiResponse = CategoryListApiResponse()
            val jsonObject = json!!.asJsonObject

            if (jsonObject.has("status") && jsonObject.get("status").asBoolean) {
                categorylistApiResponse.status= true
                if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                    val bodyObject = jsonObject.getAsJsonObject("body")

                    if (bodyObject.has("categoryList") && bodyObject.get("categoryList").isJsonArray) {
                        val businessTypeList = bodyObject.getAsJsonArray("categoryList")
                        for (element in businessTypeList) {
                            val categoryListData = JsonUtils.parseJson<CategoryListData>(element.toString())
                            categorylistApiResponse.categoryList.add(categoryListData)
                        }
                    }

                    if (bodyObject.has("total")) {
                        categorylistApiResponse.count = bodyObject.get("total").asInt
                    }
                }
            } else {
                if (jsonObject.has("code")) {
                    categorylistApiResponse.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("messages")) {
                    categorylistApiResponse.messages = jsonObject.get("messages").asString
                }
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                categorylistApiResponse.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return categorylistApiResponse
        }
    }
}
