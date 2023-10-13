package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class ContactUsData(
    @SerializedName("first_name")
    var firstName: String? = null,
    @SerializedName("last_name")
    var lastName: String? = null,
    @SerializedName("email")
    var email: String? = null,
    @SerializedName("description")
    var description: String? = null,
    @SerializedName("accept_policy")
    var acceptPolicy: String? = null,
)
