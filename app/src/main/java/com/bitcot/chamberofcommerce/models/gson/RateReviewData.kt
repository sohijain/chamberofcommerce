package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class RateReviewData(
    @SerializedName("status"             ) var status             : Boolean? = null,
    @SerializedName("code"               ) var code               : Int?     = null,
    @SerializedName("messages"           ) var messages           : String?  = null,
    @SerializedName("body"               ) var body               : RateReview?    = RateReview(),
    @SerializedName("error"              ) var error              : String?  = null,
    @SerializedName("errorMessages"      ) var errorMessages      : String?  = null,
    @SerializedName("validationMessages" ) var validationMessages : String?  = null
)

data class RateReview(
    @SerializedName("_id"            ) var Id            : String? = null,
    @SerializedName("business_id"    ) var businessId    : String? = null,
    @SerializedName("user_id"        ) var userId        : String? = null,
    @SerializedName("review"         ) var review        : String? = null,
    @SerializedName("rating"         ) var rating        : Int?    = null,
    @SerializedName("total_reviews"  ) var totalReviews  : Int?    = null,
    @SerializedName("average_rating" ) var averageRating : Int?    = null

)
