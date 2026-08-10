package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.google.gson.annotations.SerializedName

data class AiSearchHistoryResponse(
    val data: List<GeneratedAiContentResponse>,
    @SerializedName("total_items")
    val totalItems: Int,
    @SerializedName("total_page")
    val totalPage: Int,
    @SerializedName("current_page")
    val currentPage: Int,
    @SerializedName("per_page")
    val perPage: Int
)
