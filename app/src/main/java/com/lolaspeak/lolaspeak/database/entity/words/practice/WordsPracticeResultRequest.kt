package com.lolaspeak.lolaspeak.database.entity.words.practice


data class WordsPracticeResultRequest(
    val mistakeTotal: Int?,
    val trainTotal: Int,
    val word: Int
)
