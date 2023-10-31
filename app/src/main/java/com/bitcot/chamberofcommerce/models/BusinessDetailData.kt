package com.bitcot.chamberofcommerce.models

import android.os.Parcelable
import com.bitcot.chamberofcommerce.models.gson.Category
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.OperatingHours
import com.bitcot.chamberofcommerce.models.gson.OperatingHoursData
import com.bitcot.chamberofcommerce.models.gson.Portfolio
import com.bitcot.chamberofcommerce.models.gson.PortfolioData
import com.bitcot.chamberofcommerce.models.gson.Review
import com.bitcot.chamberofcommerce.models.gson.Social
import com.bitcot.chamberofcommerce.models.gson.SocialMediaLinkData
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class BusinessDetailData(
    @SerializedName("_id")
    var _id: String? = null,
    @SerializedName("country")
    var country: String? = null,
    @SerializedName("city")
    var city: String? = null,
    @SerializedName("latitude")
    var latitude: String? = null,
    @SerializedName("brand_color")
    var brandColor: String? = null,
    @SerializedName("description")
    var description: String? = null,
    @SerializedName("business_type_name")
    var businessTypeName: String? = null,
    @SerializedName("about_company")
    var aboutCompany: String? = null,
    @SerializedName("email")
    var email: String? = null,
    @SerializedName("longitude")
    var longitude: String? = null,
    @SerializedName("announcement")
    var announcement: String? = null,
    @SerializedName("website")
    var website: String? = null,
    @SerializedName("deleted_at")
    var deletedAt: String? = null,
    @SerializedName("zipcode")
    var zipcode: String? = null,
    @SerializedName("user_id")
    var userId: String? = null,
    @SerializedName("phone")
    var phone: String? = null,
    @SerializedName("company_name")
    var companyName: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("location")
    var location: String? = null,
    @SerializedName("position")
    var position: String? = null,
    @SerializedName("business_type_id")
    var businessTypeId: String? = null,
    @SerializedName("total_favorites")
    var totalFavorites: Int? = null,
    @SerializedName("is_favorite")
    var isFavorite: Int? = null,
    @SerializedName("is_review_rating")
    var isReviewRating: Int? = null,
    @SerializedName("is_open")
    var isOpen: Int? = null,
    @SerializedName("total_reviews")
    var totalReviews: Int? = null,
    @SerializedName("average_rating")
    var averageRating: Float? = null,
    @SerializedName("category")
    var category: ArrayList<CategoryData>,
    @SerializedName("portfolio")
    var portfolio: ArrayList<PortfolioData>,
    @SerializedName("social")
    var social: ArrayList<SocialMediaLinkData>,
    @SerializedName("operatingHours")
    var operatingHours: ArrayList<OperatingHoursData>,
    @SerializedName("review")
    var review: ArrayList<Review>,

) : Parcelable