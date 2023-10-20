package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class BusinessDetailsApiResponse : BaseApiResponse() {

    var getbusinessdetailLiveData : BusinessDetailData?=null

    class getbusinessdetailDeserilaizer : JsonDeserializer<BusinessDetailsApiResponse> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): BusinessDetailsApiResponse {
            val getResponse = BusinessDetailsApiResponse()
            val jsonObject = json!!.asJsonObject
            if(jsonObject.has("status")){
                getResponse.status = jsonObject.get("status").asBoolean
            }
            if(jsonObject.has("body")){
                val obj = jsonObject.get("body").asJsonObject
                getResponse.getbusinessdetailLiveData = Gson().fromJson(obj, BusinessDetailData::class.java)
            }
            if(jsonObject.has("code")){
                getResponse.code = jsonObject.get("code").asString
            }
            if(jsonObject.has("messages")){
                getResponse.messages = jsonObject.get("messages").asString
            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                getResponse.auth = Gson().fromJson(obj, Auth::class.java)
            }

            return getResponse
        }

    }
}