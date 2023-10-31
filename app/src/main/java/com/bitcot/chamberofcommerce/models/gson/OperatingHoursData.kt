package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class OperatingHoursData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("day")
    var day: String? = null,
    @SerializedName("start_time")
    var start_time: String?= null,
    @SerializedName("end_time")
    var end_time: String?= null,
    @SerializedName("is_available")
    var is_available: String?= null,
    @SerializedName("order")
    var order: String?= null
) : Parcelable