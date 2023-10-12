package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class MyOffersApiResponse : BaseApiResponse() {
    var myOffersList: ArrayList<MyActivityListData> = ArrayList()

    class myOffersListApiResponseDeserializer : JsonDeserializer<MyOffersApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): MyOffersApiResponse? {

            val myOffersListApi = MyOffersApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                myOffersListApi.status = jsonObject.get("status").asBoolean
                if (myOffersListApi.status == true) {
                    if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                        val bodyObject = jsonObject.getAsJsonObject("body")
                        if (bodyObject.has("offersListing") && bodyObject.get("offersListing").isJsonArray) {
                            val obj = bodyObject.get("offersListing").asJsonArray
                            for (i in obj) {
                                val myofferList: MyActivityListData =
                                    JsonUtils.parseJson<MyActivityListData>(i.toString())
                                myOffersListApi.myOffersList.add(myofferList)
                            }
                        }
                    }
                }
                else{
                    if (jsonObject.has("error")) {
                        myOffersListApi.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        myOffersListApi.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        myOffersListApi.validationMessages = jsonObject.get("validationMessages").asString
                    }
                }
            }

            if (jsonObject.has("code")) {
                myOffersListApi.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("messages")) {
                myOffersListApi.messages = jsonObject.get("messages").asString
            }



            return myOffersListApi
        }

    }
}