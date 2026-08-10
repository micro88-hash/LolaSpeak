package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsUserPackItem(
    val word: WordsPackItemWord,
    val mistakeTotal: Int,
    val trainTotal: Int,
    val completed: Boolean,
    val isAvailableForPractice: Boolean
)
