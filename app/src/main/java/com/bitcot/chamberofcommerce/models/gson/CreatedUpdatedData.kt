package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

class CreatedUpdatedData (
    @SerializedName("_seconds")
    var _seconds: Int? = null,
    @SerializedName("_nanoseconds")
    var _nanoseconds: Int? = null
)