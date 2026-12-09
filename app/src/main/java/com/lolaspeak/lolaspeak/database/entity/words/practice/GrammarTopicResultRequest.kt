package com.lolaspeak.lolaspeak.database.entity.words.practice


data class GrammarTopicResultRequest(
    val exerciseItem: Int,
    val trainTotal: Int,
    val mistakeTotal: Int?
)
