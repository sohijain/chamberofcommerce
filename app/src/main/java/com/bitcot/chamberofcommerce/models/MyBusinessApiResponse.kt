package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.BusinessListing
import com.bitcot.chamberofcommerce.models.gson.EventsListing
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.models.gson.MyBusiness
import com.bitcot.chamberofcommerce.models.gson.ReviewsList
import com.google.gson.*
import java.lang.reflect.Type

class MyBusinessApiResponse : BaseApiResponse() {
    var myBusinessList: ArrayList<MyActivityListData> = ArrayList()
    var bodyObject1: JsonObject?=null

    class MyBusinessApiResponseDeserializer : JsonDeserializer<MyBusinessApiResponse> {
        var bodyObject: JsonObject?=null

        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): MyBusinessApiResponse? {

            val myBusinessApi = MyBusinessApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                myBusinessApi.status = jsonObject.get("status").asBoolean
                if (myBusinessApi.status == true) {
                    if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                         bodyObject = jsonObject.getAsJsonObject("body")
                        myBusinessApi.bodyObject1= bodyObject
/*
                        if (bodyObject.has("BusinessListing") && bodyObject.get("BusinessListing").isJsonArray) {
                            val obj = bodyObject.get("BusinessListing").asJsonArray
                            for (i in obj) {
                                val myBusinessList: MyActivityListData =
                                    JsonUtils.parseJson<MyActivityListData>(i.toString())
                                myBusinessApi.myBusinessList.add(myBusinessList)
                            }
                        }
*/
                    } else {
                        if (jsonObject.has("error")) {
                            myBusinessApi.error = jsonObject.get("error").asString
                        }
                        if (jsonObject.has("errorMessages")) {
                            myBusinessApi.errorMessages = jsonObject.get("errorMessages").asString
                        }
                        if (jsonObject.has("validationMessages")) {
                            myBusinessApi.validationMessages =
                                jsonObject.get("validationMessages").asString
                        }
                    }
                }

                if (jsonObject.has("code")) {
                    myBusinessApi.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("messages")) {
                    myBusinessApi.messages = jsonObject.get("messages").asString
                }
                if (jsonObject?.has("auth") == true) {
                    val obj = jsonObject.get("auth").asJsonObject
                    myBusinessApi.auth = Gson().fromJson(obj, Auth::class.java)
                }


            }
            return myBusinessApi
        }
    }
}