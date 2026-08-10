package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

data class AiSearchHistoryResponse(
    val data: List<GeneratedAiContentResponse>,
    val totalItems: Int,
    val totalPage: Int,
    val currentPage: Int,
    val perPage: Int
)
