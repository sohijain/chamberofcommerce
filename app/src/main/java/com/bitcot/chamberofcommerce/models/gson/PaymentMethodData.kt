package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class PaymentMethodData(
    @SerializedName("limit") var limit: Int? = null,
    @SerializedName("offset") var offset: Int? = null,
    @SerializedName("total") var total: Int? = null,
    @SerializedName("listing") var listing: ArrayList<PaymentListing> = arrayListOf()
)

data class PaymentListing(
    @SerializedName("_id") var Id: String? = null,
    @SerializedName("object") var objectT: String? = null,
    @SerializedName("customer") var customer: String? = null,
    @SerializedName("type") var type: String? = null,
    @SerializedName("livemode") var livemode: Boolean? = null,
    @SerializedName("card") var card: Card? = Card()
)

data class Card(
    @SerializedName("brand") var brand: String? = null,
    @SerializedName("checks") var checks: Checks? = Checks(),
    @SerializedName("country") var country: String? = null,
    @SerializedName("exp_month") var expMonth: Int? = null,
    @SerializedName("exp_year") var expYear: Int? = null,
    @SerializedName("fingerprint") var fingerprint: String? = null,
    @SerializedName("funding") var funding: String? = null,
    @SerializedName("generated_from") var generatedFrom: String? = null,
    @SerializedName("last4") var last4: String? = null,
    @SerializedName("networks") var networks: Networks? = Networks(),
    @SerializedName("three_d_secure_usage") var threeDSecureUsage: ThreeDSecureUsage? = ThreeDSecureUsage(),
    @SerializedName("wallet") var wallet: String? = null

)

data class Checks(
    @SerializedName("address_line1_check") var addressLine1Check: String? = null,
    @SerializedName("address_postal_code_check") var addressPostalCodeCheck: String? = null,
    @SerializedName("cvc_check") var cvcCheck: String? = null
)
data class Networks (

    @SerializedName("available" ) var available : ArrayList<String> = arrayListOf(),
    @SerializedName("preferred" ) var preferred : String?           = null

)
data class ThreeDSecureUsage (

    @SerializedName("supported" ) var supported : Boolean? = null

)