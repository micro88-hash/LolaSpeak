package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsBuiltInPackItem(
    val completed: Boolean,
    val id: Int,
    val mistakeTotal: Int,
    val pack: Int,
    val position: Int,
    val trainTotal: Int,
    val word: WordsPackItemWord
)
