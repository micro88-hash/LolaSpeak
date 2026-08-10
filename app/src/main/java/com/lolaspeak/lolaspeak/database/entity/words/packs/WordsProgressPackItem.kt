package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsProgressPackItem(
    val id: Int,
    val word: String,
    val trainTotal: Int,
    val mistakeTotal: Int,
    val completed: Boolean,
    val translation: String,
    val transcription: String,
    val voiceOver: String?,
    val description: List<String>?
)
