package com.bitcot.chamberofcommerce.models.gson

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
class CreatedAt (
    @SerializedName("_seconds")
    var _seconds: Int? = null,
    @SerializedName("_nanoseconds")
    var _nanoseconds: Int? = null
) : Parcelable