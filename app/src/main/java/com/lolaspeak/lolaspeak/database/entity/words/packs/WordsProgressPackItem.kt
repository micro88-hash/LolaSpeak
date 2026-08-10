package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsProgressPackItem(
    val completed: Boolean,
    val description: List<String>?,
    val id: Int,
    val mistakeTotal: Int,
    val trainTotal: Int,
    val transcription: String,
    val translation: String,
    val voiceOver: String?,
    val word: String
)
