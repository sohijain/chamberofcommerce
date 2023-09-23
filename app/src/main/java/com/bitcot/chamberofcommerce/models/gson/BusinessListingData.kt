package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName


data class BusinessListingData(
    @SerializedName("status"             ) var status             : Boolean? = null,
    @SerializedName("code"               ) var code               : Int?     = null,
    @SerializedName("messages"           ) var messages           : String?  = null,
    @SerializedName("body"               ) var body               : Body?    = Body(),
    @SerializedName("error"              ) var error              : String?  = null,
    @SerializedName("errorMessages"      ) var errorMessages      : String?  = null,
    @SerializedName("validationMessages" ) var validationMessages : String?  = null,
    @SerializedName("category"           ) var  category : ArrayList<Category>       = arrayListOf(),
    @SerializedName("portfolio"          ) var portfolio        : ArrayList<Portfolio>      = arrayListOf(),
    @SerializedName("social"             ) var social           : ArrayList<Social>         = arrayListOf(),
    @SerializedName("operatingHours"     ) var operatingHours   : ArrayList<OperatingHours> = arrayListOf(),
    @SerializedName("review"             ) var review           : ArrayList<Review>         = arrayListOf(),
    @SerializedName("listing"            ) var listing        : ArrayList<Listing> = arrayListOf()
)
data class Category (
    @SerializedName("_id"         ) var Id         : String? = null,
    @SerializedName("category_id" ) var categoryId : String? = null,
    @SerializedName("name"        ) var name       : String? = null,
    @SerializedName("active"      ) var active     : Int?    = null

)
data class Portfolio (
    @SerializedName("_id"    ) var Id     : String? = null,
    @SerializedName("name"   ) var name   : String? = null,
    @SerializedName("active" ) var active : Int?    = null,
    @SerializedName("type"   ) var type   : String? = null,
    @SerializedName("url"    ) var url    : String? = null,
    @SerializedName("order"  ) var order  : String? = null

)
data class Social (
    @SerializedName("_id"    ) var Id     : String? = null,
    @SerializedName("name"   ) var name   : String? = null,
    @SerializedName("active" ) var active : Int?    = null,
    @SerializedName("url"    ) var url    : String? = null,
    @SerializedName("order"  ) var order  : String? = null

)
data class OperatingHours (
    @SerializedName("_id"          ) var Id          : String? = null,
    @SerializedName("end_time"     ) var endTime     : String? = null,
    @SerializedName("active"       ) var active      : Int?    = null,
    @SerializedName("is_available" ) var isAvailable : Int?    = null,
    @SerializedName("start_time"   ) var startTime   : String? = null,
    @SerializedName("day"          ) var day         : String? = null,
    @SerializedName("business_id"  ) var businessId  : String? = null,
    @SerializedName("order"        ) var order       : Int?    = null

)
data class Review (
    @SerializedName("_id"            ) var Id           : String? = null,
    @SerializedName("user_name"      ) var userName     : String? = null,
    @SerializedName("rating"         ) var rating       : Int?    = null,
    @SerializedName("active"         ) var active       : Int?    = null,
    @SerializedName("review_user_id" ) var reviewUserId : String? = null,
    @SerializedName("review"         ) var review       : String? = null,
    @SerializedName("business_id"    ) var businessId   : String? = null

)
data class Listing (
    @SerializedName("_id"                ) var Id               : String?                   = null,
    @SerializedName("country"            ) var country          : String?                   = null,
    @SerializedName("city"               ) var city             : String?                   = null,
    @SerializedName("latitude"           ) var latitude         : String?                   = null,
    @SerializedName("brand_color"        ) var brandColor       : String?                   = null,
    @SerializedName("description"        ) var description      : String?                   = null,
    @SerializedName("business_type_name" ) var businessTypeName : String?                   = null,
    @SerializedName("about_company"      ) var aboutCompany     : String?                   = null,
    @SerializedName("email"              ) var email            : String?                   = null,
    @SerializedName("longitude"          ) var longitude        : String?                   = null,
    @SerializedName("announcement"       ) var announcement     : String?                   = null,
    @SerializedName("website"            ) var website          : String?                   = null,
    @SerializedName("deleted_at"         ) var deletedAt        : String?                   = null,
    @SerializedName("zipcode"            ) var zipcode          : String?                   = null,
    @SerializedName("user_id"            ) var userId           : String?                   = null,
    @SerializedName("phone"              ) var phone            : String?                   = null,
    @SerializedName("company_name"       ) var companyName      : String?                   = null,
    @SerializedName("name"               ) var name             : String?                   = null,
    @SerializedName("location"           ) var location         : String?                   = null,
    @SerializedName("position"           ) var position         : String?                   = null,
    @SerializedName("business_type_id"   ) var businessTypeId   : String?                   = null,
    @SerializedName("total_favorites"    ) var totalFavorites   : Int?                      = null,
    @SerializedName("is_favorite"        ) var isFavorite       : Int?                      = null,
    @SerializedName("is_review_rating"   ) var isReviewRating   : Int?                      = null,
    @SerializedName("is_open"            ) var isOpen           : Int?                      = null,
    @SerializedName("total_reviews"      ) var totalReviews     : Int?                      = null,
    @SerializedName("average_rating"     ) var averageRating    : Float?                      = null,
    @SerializedName("category"           ) var category         : ArrayList<Category>       = arrayListOf(),
    @SerializedName("portfolio"          ) var portfolio        : ArrayList<Portfolio>      = arrayListOf(),
    @SerializedName("social"             ) var social           : ArrayList<Social>         = arrayListOf(),
    @SerializedName("operatingHours"     ) var operatingHours   : ArrayList<OperatingHours> = arrayListOf(),
    @SerializedName("review"             ) var review           : ArrayList<Review>         = arrayListOf()

)
data class Body (
    @SerializedName("limit"            ) var limit          : Int?               = null,
    @SerializedName("offset"           ) var offset         : Int?               = null,
    @SerializedName("last_document_id" ) var lastDocumentId : String?            = null,
    @SerializedName("total"            ) var total          : Int?               = null,
    @SerializedName("listing"          ) var listing        : ArrayList<Listing> = arrayListOf()

)