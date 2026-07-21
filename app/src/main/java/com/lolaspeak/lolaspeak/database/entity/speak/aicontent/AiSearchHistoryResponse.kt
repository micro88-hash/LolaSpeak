package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import androidx.room.ColumnInfo

data class AiSearchHistoryResponse(
    @ColumnInfo("current_page")
    val currentPage: Int,
    val data: List<GeneratedAiContentResponse>,
    @ColumnInfo("per_page")
    val perPage: Int,
    @ColumnInfo("total_items")
    val totalItems: Int,
    @ColumnInfo("total_page")
    val totalPage: Int
)
