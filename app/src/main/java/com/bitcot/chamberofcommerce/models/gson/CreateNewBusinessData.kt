package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class CreateNewBusinessData (
    @SerializedName("_id")
    var _id : String?=null,
    @SerializedName("user_id")
    var user_id : String?=null,
    @SerializedName("business_type_id")
    var business_type_id : String?=null,
    @SerializedName("name")
    var name : String?=null,
    @SerializedName("email")
    var email : String?=null,
    @SerializedName("phone")
    var phone : String?=null,
    @SerializedName("website")
    var website : String?=null,
    @SerializedName("company_name")
    var company_name : String?=null,
    @SerializedName("position")
    var position : String?=null,
    @SerializedName("location")
    var location : String?=null,
    @SerializedName("city")
    var city : String?=null,
    @SerializedName("zipcode")
    var zipcode : String?=null,
    @SerializedName("country")
    var country : String?=null,
    @SerializedName("brand_color")
    var brand_color : String?=null,
    @SerializedName("latitude")
    var latitude : String?=null,
    @SerializedName("longitude")
    var longitude : String?=null,
    @SerializedName("announcement")
    var announcement : String?=null,
    @SerializedName("description")
    var description : String?=null,
    @SerializedName("about_company")
    var about_company :String?=null,
    @SerializedName("category")
    var category :ArrayList<CategoryBusinessData>,
    @SerializedName("portfolio")
    var portfolio : ArrayList<PortfolioData>,
    @SerializedName("social_media_link")
    var social_media_link : ArrayList<SocialMediaLinkData>,
    @SerializedName("operating_hours")
    var operating_hours : ArrayList<OperatingHoursData>


    )