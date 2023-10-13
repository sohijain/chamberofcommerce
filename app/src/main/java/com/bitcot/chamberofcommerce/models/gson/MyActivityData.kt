package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

class MyActivityData (
    @SerializedName("status"             ) var status             : Boolean? = null,
    @SerializedName("code"               ) var code               : Int?     = null,
    @SerializedName("messages"           ) var messages           : String?  = null,
    @SerializedName("body"               ) var body               : MyBusiness?    = MyBusiness(),
    @SerializedName("error"              ) var error              : String?  = null,
    @SerializedName("errorMessages"      ) var errorMessages      : String?  = null,
    @SerializedName("validationMessages" ) var validationMessages : String?  = null,
    @SerializedName("auth"               ) var auth               : Authenti?    = Authenti()
)
data class OffersListing (
    @SerializedName("_id"                  ) var Id                 : String?    = null,
    @SerializedName("end_date"             ) var endDate            : String?    = null,
    @SerializedName("category_name"        ) var categoryName       : String?    = null,
    @SerializedName("created_at"           ) var createdAt          : CreatedAt? = CreatedAt(),
    @SerializedName("description"          ) var description        : String?    = null,
    @SerializedName("title"                ) var title              : String?    = null,
    @SerializedName("is_deleted"           ) var isDeleted          : Int?       = null,
    @SerializedName("event_type"           ) var eventType          : Int?       = null,
    @SerializedName("start_date"           ) var startDate          : String?    = null,
    @SerializedName("image"                ) var image              : String?    = null,
    @SerializedName("business_name"        ) var businessName       : String?    = null,
    @SerializedName("active"               ) var active             : Int?       = null,
    @SerializedName("promocode"            ) var promocode          : String?    = null,
    @SerializedName("deleted_at"           ) var deletedAt          : String?    = null,
    @SerializedName("terms_and_conditions" ) var termsAndConditions : String?    = null,
    @SerializedName("is_expired"           ) var isExpired          : Int?       = null,
    @SerializedName("user_id"              ) var userId             : String?    = null,
    @SerializedName("company_name"         ) var companyName        : String?    = null,
    @SerializedName("business_id"          ) var businessId         : String?    = null,
    @SerializedName("status"               ) var status             : Int?       = null,
    @SerializedName("_status"              ) var Status             : String?    = null

)
data class ReviewsList (
    @SerializedName("_id"            ) var Id           : String?    = null,
    @SerializedName("user_name"      ) var userName     : String?    = null,
    @SerializedName("rating"         ) var rating       : Int?       = null,
    @SerializedName("active"         ) var active       : Int?       = null,
    @SerializedName("review_user_id" ) var reviewUserId : String?    = null,
    @SerializedName("review"         ) var review       : String?    = null,
    @SerializedName("business_id"    ) var businessId   : String?    = null,
    @SerializedName("created_at"     ) var createdAt    : CreatedAt? = CreatedAt()
)
data class BusinessListing (
    @SerializedName("_id"                ) var Id               : String?                = null,
    @SerializedName("country"            ) var country          : String?                = null,
    @SerializedName("total_favorites"    ) var totalFavorites   : Int?                   = null,
    @SerializedName("city"               ) var city             : String?                = null,
    @SerializedName("latitude"           ) var latitude         : String?                = null,
    @SerializedName("created_at"         ) var createdAt        : CreatedAt?             = CreatedAt(),
    @SerializedName("brand_color"        ) var brandColor       : String?                = null,
    @SerializedName("description"        ) var description      : String?                = null,
    @SerializedName("business_type_name" ) var businessTypeName : String?                = null,
    @SerializedName("about_company"      ) var aboutCompany     : String?                = null,
    @SerializedName("is_deleted"         ) var isDeleted        : Int?                   = null,
    @SerializedName("email"              ) var email            : String?                = null,
    @SerializedName("longitude"          ) var longitude        : String?                = null,
    @SerializedName("announcement"       ) var announcement     : String?                = null,
    @SerializedName("website"            ) var website          : String?                = null,
    @SerializedName("active"             ) var active           : Int?                   = null,
    @SerializedName("deleted_at"         ) var deletedAt        : String?                = null,
    @SerializedName("zipcode"            ) var zipcode          : String?                = null,
    @SerializedName("user_id"            ) var userId           : String?                = null,
    @SerializedName("phone"              ) var phone            : String?                = null,
    @SerializedName("company_name"       ) var companyName      : String?                = null,
    @SerializedName("name"               ) var name             : String?                = null,
    @SerializedName("location"           ) var location         : String?                = null,
    @SerializedName("position"           ) var position         : String?                = null,
    @SerializedName("business_type_id"   ) var businessTypeId   : String?                = null,
    @SerializedName("is_featured"        ) var isFeatured       : Int?                   = null,
    @SerializedName("status"             ) var status           : Int?                   = null,
    @SerializedName("qr_path"            ) var qrPath           : String?                = null,
    @SerializedName("qr_url"             ) var qrUrl            : String?                = null,
    @SerializedName("total_reviews"      ) var totalReviews     : Int?                   = null,
    @SerializedName("average_rating"     ) var averageRating    : Int?                   = null,
    @SerializedName("_status"            ) var Status           : String?                = null,
    @SerializedName("reviewsList"        ) var reviewsList      : ArrayList<ReviewsList> = arrayListOf()
)
data class MyBusiness (

    @SerializedName("BusinessListing" ) var BusinessListing : ArrayList<BusinessListing> = arrayListOf(),
    @SerializedName("offersListing"   ) var offersListing   : ArrayList<OffersListing>   = arrayListOf(),
    @SerializedName("eventsListing"   ) var eventsListing   : ArrayList<EventsListing>   = arrayListOf()

)
data class EventsListing (
    @SerializedName("_id"              ) var Id              : String?           = null,
    @SerializedName("end_date"         ) var endDate         : String?           = null,
    @SerializedName("category_name"    ) var categoryName    : String?           = null,
    @SerializedName("latitude"         ) var latitude        : String?           = null,
    @SerializedName("created_at"       ) var createdAt       : CreatedAt?        = CreatedAt(),
    @SerializedName("description"      ) var description     : String?           = null,
    @SerializedName("title"            ) var title           : String?           = null,
    @SerializedName("is_deleted"       ) var isDeleted       : Int?              = null,
    @SerializedName("event_type"       ) var eventType       : Int?              = null,
    @SerializedName("category_id"      ) var categoryId      : String?           = null,
    @SerializedName("longitude"        ) var longitude       : String?           = null,
    @SerializedName("start_date"       ) var startDate       : String?           = null,
    @SerializedName("image"            ) var image           : String?           = null,
    @SerializedName("business_name"    ) var businessName    : String?           = null,
    @SerializedName("address"          ) var address         : String?           = null,
    @SerializedName("active"           ) var active          : Int?              = null,
    @SerializedName("deleted_at"       ) var deletedAt       : String?           = null,
    @SerializedName("is_expired"       ) var isExpired       : Int?              = null,
    @SerializedName("user_id"          ) var userId          : String?           = null,
    @SerializedName("company_name"     ) var companyName     : String?           = null,
    @SerializedName("time"             ) var time            : String?           = null,
    @SerializedName("business_id"      ) var businessId      : String?           = null,
    @SerializedName("status"           ) var status          : Int?              = null,
    @SerializedName("total_interested" ) var totalInterested : Int?              = null,
    @SerializedName("user_interested"  ) var userInterested  : ArrayList<String> = arrayListOf(),
    @SerializedName("_status"          ) var Status          : String?           = null

)
data class Authenti (

    @SerializedName("code"       ) var code      : Int?    = null,
    @SerializedName("messages"   ) var messages  : String? = null,
    @SerializedName("error_code" ) var errorCode : String? = null,
    @SerializedName("error"      ) var error     : Error?  = Error()

)

data class Created (
    @SerializedName("_seconds"     ) var Seconds     : Int? = null,
    @SerializedName("_nanoseconds" ) var Nanoseconds : Int? = null

)
