package com.bitcot.chamberofcommerce.models

import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type

class AddCategoryApiResponse : BaseApiResponse(){
    var addCategory :CategoryData?= null
    class AddCategoryApiDeserializer : JsonDeserializer<AddCategoryApiResponse>{
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): AddCategoryApiResponse {
            val addcategoryApi = AddCategoryApiResponse()
            val jsonObject = json!!.asJsonObject
            if (jsonObject.has("body")) {
                if (jsonObject.get("body").isJsonObject){
                    val obj = jsonObject.get("body").asJsonObject
                    val gson = Gson()
                    addcategoryApi.addCategory = gson.fromJson(obj, CategoryData::class.java)
                }
            }
            if(jsonObject.has("status")) {
                addcategoryApi.status = jsonObject.get("status").asBoolean
            }
            else {
                if (jsonObject.has("code")) {
                    addcategoryApi.code = jsonObject.get("code").asString
                }
                if (jsonObject.has("messages")) {
                    addcategoryApi.messages = jsonObject.get("messages").asString
                }
                if (jsonObject.has("error")) {
                    addcategoryApi.code = jsonObject.get("error").asString
                }
                if (jsonObject.has("errorMessages")) {
                    addcategoryApi.code = jsonObject.get("errorMessages").asString
                }
                if (jsonObject.has("validationMessages")) {
                    addcategoryApi.code = jsonObject.get("validationMessages").asString
                }

            }
            if (jsonObject?.has("auth") == true) {
                val obj = jsonObject.get("auth").asJsonObject
                addcategoryApi.auth = Gson().fromJson(obj, Auth::class.java)
            }


            return addcategoryApi
        }

    }
}