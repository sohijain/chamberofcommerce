package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class CategoryListData(
    @SerializedName("_id") var Id: String? = null,
    @SerializedName("is_deleted") var isDeleted: String? = null,
    @SerializedName("updated_at") var updatedAt: UpdatedAt? = UpdatedAt(),
    @SerializedName("name") var name: String? = null,
    @SerializedName("active") var active: Int? = null,
    @SerializedName("created_at") var createdAt: CreatedAt? = CreatedAt(),
    @SerializedName("deleted_at") var deletedAt: String? = null,
    @SerializedName("status") var status: Int? = null,
    @SerializedName("type") var type: Int? = null,
    @SerializedName("isSelected") var isSelected: Boolean? = false
)
