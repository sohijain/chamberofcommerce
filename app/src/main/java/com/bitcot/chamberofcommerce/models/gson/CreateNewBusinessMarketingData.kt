package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

class CreateNewBusinessMarketingData(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("title")
    var title: String? = null,
    @SerializedName("description")
    var description: String? = null,
    @SerializedName("start_date")
    var startDate: String? = null,
    @SerializedName("end_date")
    var endDate: String? = null,
    @SerializedName("promocode")
    var promocode: String? = null,
    @SerializedName("terms_and_conditions")
    var termsAndConditions: String? = null,
    @SerializedName("user_id")
    var userId: String? = null,
    @SerializedName("business_id")
    var businessId: String? = null
)