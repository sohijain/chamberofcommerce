package com.bitcot.chamberofcommerce.models.gson


import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class CategoryData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("name")
    var name: String?= null,
    @SerializedName("category_id")
    var category_id: String?= null
) : Parcelable