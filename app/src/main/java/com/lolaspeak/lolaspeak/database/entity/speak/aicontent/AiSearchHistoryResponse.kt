package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

data class AiSearchHistoryResponse(
    val currentPage: Int,
    val data: List<GeneratedAiContentResponse>,
    val perPage: Int,
    val totalItems: Int,
    val totalPage: Int
)
