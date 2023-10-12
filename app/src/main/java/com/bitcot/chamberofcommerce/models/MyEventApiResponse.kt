package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class MyEventApiResponse : BaseApiResponse() {
    var myeventList: ArrayList<MyActivityListData> = ArrayList()

    class myeventListApiResponseDeserializer : JsonDeserializer<MyEventApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): MyEventApiResponse? {

            val myeventListApi = MyEventApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                myeventListApi.status = jsonObject.get("status").asBoolean
                if (myeventListApi.status == true) {
                    if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                        val bodyObject = jsonObject.getAsJsonObject("body")
                        if (bodyObject.has("eventsListing") && bodyObject.get("eventsListing").isJsonArray) {
                            val obj = bodyObject.get("eventsListing").asJsonArray
                            for (i in obj) {
                                val myeventList: MyActivityListData =
                                    JsonUtils.parseJson<MyActivityListData>(i.toString())
                                myeventListApi.myeventList.add(myeventList)
                            }
                        }
                    }
                }
                else{
                    if (jsonObject.has("error")) {
                        myeventListApi.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        myeventListApi.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        myeventListApi.validationMessages = jsonObject.get("validationMessages").asString
                    }
                }
            }

            if (jsonObject.has("code")) {
                myeventListApi.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("messages")) {
                myeventListApi.messages = jsonObject.get("messages").asString
            }



            return myeventListApi
        }

    }
}