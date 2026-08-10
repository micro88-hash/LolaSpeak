package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsBuiltInPackItem(
    val id: Int,
    val word: WordsPackItemWord,
    val position: Int,
    val pack: Int,
    val mistakeTotal: Int,
    val trainTotal: Int,
    val completed: Boolean
)
