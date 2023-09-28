package com.bitcot.chamberofcommerce.models.gson


import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

data class LoginData (
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("first_name")
    var first_name: String?= null,
    @SerializedName("last_name")
    var last_name: String?= null,
    @SerializedName("email")
    var email: String?= null,
    @SerializedName("role")
    var role: String?= null,
    @SerializedName("profile")
    var profile: String?= null,
    @SerializedName("active")
    var active: Int?= null,
    @SerializedName("status")
    var status: Int?= null,
    @SerializedName("access_token")
    var access_token: String?= null,
    @SerializedName("own_business")
    var own_business: ArrayList<OwnBusinessData>? = ArrayList()

        )