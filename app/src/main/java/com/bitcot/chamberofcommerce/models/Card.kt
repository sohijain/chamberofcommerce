package com.bitcot.chamberofcommerce.models

import com.google.gson.annotations.SerializedName

class Card(
    @SerializedName("address_city")
    var address_city: String? = null,
    @SerializedName("address_country")
    var address_country: String? = null,
    @SerializedName("address_line1")
    var address_line1: String? = null,
    @SerializedName("address_line1_check")
    var address_line1_check: String? = null,
    @SerializedName("address_line2")
    var address_line2: String? = null,
    @SerializedName("address_state")
    var address_state: String? = null,
    @SerializedName(" address_zip")
    var address_zip: String? = null,
    @SerializedName("address_zip_check")
    var address_zip_check: String? = null,
    @SerializedName(" brand")
    var brand: String? = null,
    @SerializedName(" country")
    var country: String? = null,
    @SerializedName("customer")
    var customer: String? = null,
    @SerializedName("cvc_check")
    var cvc_check: String? = null,
    @SerializedName("default")
    var default: Boolean? = null,
    @SerializedName("dynamic_last4")
    var dynamic_last4: String? = null,
    @SerializedName("exp_month")
    var exp_month: Int? = null,
    @SerializedName("exp_year")
    var exp_year: Int? = null,
    @SerializedName("fingerprint")
    var fingerprint: String? = null,
    @SerializedName("funding")
    var funding: String? = null,
    @SerializedName("id")
    var id: String? = null,
    @SerializedName("last4")
    var last4: String? = null,
    @SerializedName(" metadata")
    var metadata: Metadata? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("object")
    var `object`: String? = null,
    @SerializedName(" tokenization_method")
    var tokenization_method: String? = null,

    var isSelected: Boolean = true
)