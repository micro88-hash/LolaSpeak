package com.lolaspeak.lolaspeak.database.entity.words.practice


data class WordsPracticeResultRequest(
    val word: Int,
    val trainTotal: Int,
    val mistakeTotal: Int?
)
