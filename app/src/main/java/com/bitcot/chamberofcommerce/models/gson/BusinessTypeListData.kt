package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class BusinessTypeListData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("active")
    var active: Int? = null,
    @SerializedName("created_at")
    var created_at: CreatedUpdatedData? = null,
    @SerializedName("deleted_at")
    var deleted_at: String? = null,
    @SerializedName("is_deleted")
    var is_deleted: Int? = null,
    @SerializedName("name")
    var name: String?= null,
    @SerializedName("status")
    var status: String?= null,
    @SerializedName("updated_at")
    var updated_at: CreatedUpdatedData? = null
)