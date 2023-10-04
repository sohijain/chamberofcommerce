package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class EventDetailData(
@SerializedName("status"             ) var status             : Boolean? = null,
@SerializedName("code"               ) var code               : Int?     = null,
@SerializedName("messages"           ) var messages           : String?  = null,
@SerializedName("body"               ) var body               : EventDetailBody?    = EventDetailBody(),
@SerializedName("error"              ) var error              : String?  = null,
@SerializedName("errorMessages"      ) var errorMessages      : String?  = null,
@SerializedName("validationMessages" ) var validationMessages : String?  = null,
@SerializedName("auth"               ) var auth               : Auth?    = Auth()
)
 data class EventDetailBody (

    @SerializedName("_id"           ) var Id           : String?             = null,
    @SerializedName("end_date"      ) var endDate      : String?             = null,
    @SerializedName("category_name" ) var categoryName : String?             = null,
    @SerializedName("latitude"      ) var latitude     : String?             = null,
    @SerializedName("created_at"    ) var createdAt    : EventDetailCreatedAt?   = EventDetailCreatedAt(),
    @SerializedName("description"   ) var description  : String?             = null,
    @SerializedName("title"         ) var title        : String?             = null,
    @SerializedName("event_type"    ) var eventType    : Int?                = null,
    @SerializedName("category_id"   ) var categoryId   : String?             = null,
    @SerializedName("start_date"    ) var startDate    : String?             = null,
    @SerializedName("longitude"     ) var longitude    : String?             = null,
    @SerializedName("image"         ) var image        : String?             = null,
    @SerializedName("business_name" ) var businessName : String?             = null,
    @SerializedName("address"       ) var address      : String?             = null,
    @SerializedName("active"        ) var active       : Int?                = null,
    @SerializedName("user_id"       ) var userId       : String?             = null,
    @SerializedName("company_name"  ) var companyName  : String?             = null,
    @SerializedName("time"          ) var time         : String?             = null,
    @SerializedName("business_id"   ) var businessId   : String?             = null,
    @SerializedName("status"        ) var status       : Int?                = null,
    @SerializedName("upcoming"      ) var upcoming     : ArrayList<Upcoming> = arrayListOf()

)
data class Upcoming (
    @SerializedName("_id"         ) var Id          : String?    = null,
    @SerializedName("end_date"    ) var endDate     : String?    = null,
    @SerializedName("image"       ) var image       : String?    = null,
    @SerializedName("address"     ) var address     : String?    = null,
    @SerializedName("latitude"    ) var latitude    : Double?    = null,
    @SerializedName("active"      ) var active      : Int?       = null,
    @SerializedName("created_at"  ) var createdAt   : CreatedAt? = CreatedAt(),
    @SerializedName("description" ) var description : String?    = null,
    @SerializedName("title"       ) var title       : String?    = null,
    @SerializedName("event_type"  ) var eventType   : Int?       = null,
    @SerializedName("category_id" ) var categoryId  : String?    = null,
    @SerializedName("user_id"     ) var userId      : String?    = null,
    @SerializedName("time"        ) var time        : String?    = null,
    @SerializedName("business_id" ) var businessId  : String?    = null,
    @SerializedName("status"      ) var status      : Int?       = null,
    @SerializedName("start_date"  ) var startDate   : String?    = null,
    @SerializedName("longitude"   ) var longitude   : Double?    = null,
    @SerializedName("is_featured" ) var isFeatured  : Int?       = null
)
data class EventDetailCreatedAt (
    @SerializedName("_seconds"     ) var Seconds     : Int? = null,
    @SerializedName("_nanoseconds" ) var Nanoseconds : Int? = null

)
data class Auth (
    @SerializedName("code"     ) var code     : Int?    = null,
    @SerializedName("messages" ) var messages : String? = null

)

