package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class PortfolioData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("url")
    var url: String?= null,
    @SerializedName("order")
    var order: String?= null,
    @SerializedName("type")
    var type: String?= null,
    @SerializedName("file_path")
    var filePath: String?= null
) : Parcelable