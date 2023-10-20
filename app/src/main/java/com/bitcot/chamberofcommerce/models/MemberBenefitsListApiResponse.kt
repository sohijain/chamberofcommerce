package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.models.gson.MemberBenefitsDataList
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class MemberBenefitsListApiResponse : BaseApiResponse() {
    var memberbenefitsList: ArrayList<MemberBenefitsDataList> = ArrayList()
    var total: Int? = null

    class MemberbenefitsListApiResponseDeserializer : JsonDeserializer<MemberBenefitsListApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): MemberBenefitsListApiResponse? {

            val memberbenefitsListApi = MemberBenefitsListApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                memberbenefitsListApi.status = jsonObject.get("status").asBoolean
                if (memberbenefitsListApi.status == true) {
                    if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                        val bodyObject = jsonObject.getAsJsonObject("body")
                        if (bodyObject.has("listing") && bodyObject.get("listing").isJsonArray) {
                            val obj = bodyObject.get("listing").asJsonArray
                            for (i in obj) {
                                val memberbenefitsList: MemberBenefitsDataList =
                                    JsonUtils.parseJson<MemberBenefitsDataList>(i.toString())
                                memberbenefitsListApi.memberbenefitsList.add(memberbenefitsList)
                            }
                        }
                        if (bodyObject.has("total")) {
                            memberbenefitsListApi.total = bodyObject.get("total").asInt
                        }

                    }
                }
                else{
                    if (jsonObject.has("error")) {
                        memberbenefitsListApi.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        memberbenefitsListApi.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        memberbenefitsListApi.validationMessages = jsonObject.get("validationMessages").asString
                    }
                }
            }

            if (jsonObject.has("code")) {
                memberbenefitsListApi.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("messages")) {
                memberbenefitsListApi.messages = jsonObject.get("messages").asString
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                memberbenefitsListApi.auth = Gson().fromJson(obj, Auth::class.java)
            }



            return memberbenefitsListApi
        }

    }
}