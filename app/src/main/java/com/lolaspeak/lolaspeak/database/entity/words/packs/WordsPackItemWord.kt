package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsPackItemWord(
    val description: List<String>?,
    val id: Int,
    val text: String,
    val transcription: String,
    val translation: String,
    val voiceOver: String?
)
