package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class Favorite(
    @SerializedName("business_id"     ) var businessId     : String? = null,
    @SerializedName("is_favorite"     ) var isFavorite     : Int?    = null,
    @SerializedName("total_favorites" ) var totalFavorites : Int?    = null

)
