package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.CreateNewBusinessData
import com.bitcot.chamberofcommerce.models.gson.CreatePaymentPlanData
import com.bitcot.chamberofcommerce.models.gson.MemberBenefitsDataList
import com.bitcot.chamberofcommerce.models.gson.PaymentMethodData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class CreatePaymentPlanApiResponse : BaseApiResponse() {
    var total: Int? = null
    var createPaymentPlanData : CreatePaymentPlanData?= null

    class CreatePaymentPlanApiResponseDeserializer :
        JsonDeserializer<CreatePaymentPlanApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): CreatePaymentPlanApiResponse? {

            val createPaymentPlanApiResponse = CreatePaymentPlanApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("status")) {
                createPaymentPlanApiResponse.status = jsonObject.get("status").asBoolean
                if (createPaymentPlanApiResponse.status == true) {
                    if (jsonObject.has("body") && jsonObject.get("body").isJsonObject) {
                        val bodyObject = jsonObject.getAsJsonObject("body")
                        createPaymentPlanApiResponse.createPaymentPlanData =
                            Gson().fromJson(bodyObject, CreatePaymentPlanData::class.java)
                        }
                    }
                }
                else{
                    if (jsonObject.has("error")) {
                        createPaymentPlanApiResponse.error = jsonObject.get("error").asString
                    }
                    if (jsonObject.has("errorMessages")) {
                        createPaymentPlanApiResponse.errorMessages = jsonObject.get("errorMessages").asString
                    }
                    if (jsonObject.has("validationMessages")) {
                        createPaymentPlanApiResponse.validationMessages = jsonObject.get("validationMessages").asString
                    }
                }


            if (jsonObject.has("code")) {
                createPaymentPlanApiResponse.code = jsonObject.get("code").asString
            }
            if (jsonObject.has("messages")) {
                createPaymentPlanApiResponse.messages = jsonObject.get("messages").asString
            }



            return createPaymentPlanApiResponse
        }

    }
}