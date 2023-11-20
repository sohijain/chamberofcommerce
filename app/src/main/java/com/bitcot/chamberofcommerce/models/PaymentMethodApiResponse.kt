package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.AddCardData
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.ContactUsData
import com.bitcot.chamberofcommerce.models.gson.PaymentMethodData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class PaymentMethodApiResponse : BaseApiResponse() {
    var paymentMethodData : PaymentMethodData?= null
    class PaymentMethodApiDeserializer : JsonDeserializer<PaymentMethodApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): PaymentMethodApiResponse {
            val paymentPlanApiResponse = PaymentMethodApiResponse()
            val jsonObject = json?.asJsonObject
            if (jsonObject?.has("body") == true) {
                if (jsonObject.get("body").isJsonObject){
                    val paymentMethod = jsonObject.get("body").asJsonObject
                    val gson = Gson()
                    paymentPlanApiResponse.paymentMethodData = gson.fromJson(paymentMethod, PaymentMethodData::class.java)
                }
            }
            if(jsonObject?.has("status") == true) {
                paymentPlanApiResponse.status = jsonObject.get("status").asBoolean
            }
            else {
                if (jsonObject?.has("code") == true) {
                    paymentPlanApiResponse.code = jsonObject.get("code").asString
                }
                if (jsonObject?.has("messages") == true) {
                    paymentPlanApiResponse.messages = jsonObject.get("messages").asString
                }
                if (jsonObject?.has("error") == true) {
                    paymentPlanApiResponse.code = jsonObject.get("error").asString
                }
                if (jsonObject?.has("errorMessages") == true) {
                    paymentPlanApiResponse.code = jsonObject.get("errorMessages").asString
                }
                if (jsonObject?.has("validationMessages") == true) {
                    paymentPlanApiResponse.code = jsonObject.get("validationMessages").asString
                }

            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                paymentPlanApiResponse.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return paymentPlanApiResponse
        }

    }
}
