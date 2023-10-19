package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class BusinessTypeListData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("active")
    var active: Int? = null,
    @SerializedName("created_at")
    var created_at: CreatedAt? = null,
    @SerializedName("deleted_at")
    var deleted_at: String? = null,
    @SerializedName("is_deleted")
    var is_deleted: Int? = null,
    @SerializedName("name")
    var name: String?= null,
    @SerializedName("status")
    var status: String?= null,
    @SerializedName("updated_at")
    var updated_at: UpdatedAt? = null
) : Parcelable