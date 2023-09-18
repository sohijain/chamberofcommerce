package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName
import retrofit2.http.Body

class BusinessTYpeData(
    @SerializedName("total")
    var total: Int? = null,
    @SerializedName("limit")
    var limit: Int? = null,
    @SerializedName("lastDocumentId")
    var lastDocumentId: String? = null,
    @SerializedName("businessTypeList")
    var businessTypeList: ArrayList<BusinessTypeListData>
)