package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class AiSearchHistoryResponse(
    @SerializedName("current_page")
    val currentPage: Int,
    val data: List<GeneratedAiContentResponse>,
    @SerializedName("per_page")
    val perPage: Int,
    @SerializedName("total_items")
    val totalItems: Int,
    @SerializedName("total_page")
    val totalPage: Int
)
