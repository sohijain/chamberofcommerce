package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName


//data class BusinessListingData(
//    @SerializedName("status"        ) var status        : Boolean? = null,
//    @SerializedName("code"          ) var code          : Int?     = null,
//    @SerializedName("messages"      ) var messages      : String?  = null,
//    @SerializedName("error"         ) var error         : String?  = null,
//    @SerializedName("errorMessages" ) var errorMessages : String?  = null,
//    @SerializedName("body"          ) var body          : Body?    = Body()
//)
//data class Category (
//    @SerializedName("_id"        ) var Id        : String? = null,
//    @SerializedName("id"         ) var id        : String? = null,
//    @SerializedName("name"       ) var name      : String? = null,
//    @SerializedName("event_type" ) var eventType : String? = null
//
//)
//data class Portfolio (
//    @SerializedName("_id"        ) var Id        : String? = null,
//    @SerializedName("name"       ) var name      : String? = null,
//    @SerializedName("url"        ) var url       : String? = null,
//    @SerializedName("order"      ) var order     : String? = null,
//    @SerializedName("type"       ) var type      : String? = null,
//    @SerializedName("event_type" ) var eventType : String? = null
//
//)
//data class SocialMediaLink (
//    @SerializedName("_id"        ) var Id        : String? = null,
//    @SerializedName("name"       ) var name      : String? = null,
//    @SerializedName("url"        ) var url       : String? = null,
//    @SerializedName("order"      ) var order     : String? = null,
//    @SerializedName("event_type" ) var eventType : String? = null
//
//)
//data class OperatingHours (
//    @SerializedName("_id"        ) var Id        : String? = null,
//    @SerializedName("day"        ) var day       : String? = null,
//    @SerializedName("url"        ) var url       : String? = null,
//    @SerializedName("order"      ) var order     : String? = null,
//    @SerializedName("event_type" ) var eventType : String? = null
//
//)
//data class Listing (
//    @SerializedName("country"           ) var country         : String?                    = null,
//    @SerializedName("website"           ) var website         : String?                    = null,
//    @SerializedName("city"              ) var city            : String?                    = null,
//    @SerializedName("brand_color"       ) var brandColor      : String?                    = null,
//    @SerializedName("description"       ) var description     : String?                    = null,
//    @SerializedName("deleted_at"        ) var deletedAt       : String?                    = null,
//    @SerializedName("zipcode"           ) var zipcode         : String?                    = null,
//    @SerializedName("about_company"     ) var aboutCompany    : String?                    = null,
//    @SerializedName("user_id"           ) var userId          : String?                    = null,
//    @SerializedName("phone"             ) var phone           : String?                    = null,
//    @SerializedName("company_name"      ) var companyName     : String?                    = null,
//    @SerializedName("name"              ) var name            : String?                    = null,
//    @SerializedName("location"          ) var location        : String?                    = null,
//    @SerializedName("latitude"          ) var latitude        : String?                    = null,
//    @SerializedName("longitude"         ) var longitude       : String?                    = null,
//    @SerializedName("position"          ) var position        : String?                    = null,
//    @SerializedName("email"             ) var email           : String?                    = null,
//    @SerializedName("is_open"           ) var isOpen          : Int?                       = null,
//    @SerializedName("announcement"      ) var announcement    : String?                    = null,
//    @SerializedName("category"          ) var category        : ArrayList<Category>        = arrayListOf(),
//    @SerializedName("portfolio"         ) var portfolio       : ArrayList<Portfolio>       = arrayListOf(),
//    @SerializedName("social_media_link" ) var socialMediaLink : ArrayList<SocialMediaLink> = arrayListOf(),
//    @SerializedName("operating_hours"   ) var operatingHours  : ArrayList<OperatingHours>  = arrayListOf()
//
//)
//data class Body (
//    @SerializedName("limit"            ) var limit          : Int?               = null,
//    @SerializedName("offset"           ) var offset         : Int?               = null,
//    @SerializedName("total"            ) var total          : Int?               = null,
//    @SerializedName("last_document_id" ) var lastDocumentId : String?            = null,
//    @SerializedName("filter"           ) var filter         : String?            = null,
//    @SerializedName("listing"          ) var listing        : ArrayList<Listing> = arrayListOf()
//
//)
