package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsUserPackItem(
    val completed: Boolean,
    val isAvailableForPractice: Boolean,
    val mistakeTotal: Int,
    val trainTotal: Int,
    val word: WordsPackItemWord
)
