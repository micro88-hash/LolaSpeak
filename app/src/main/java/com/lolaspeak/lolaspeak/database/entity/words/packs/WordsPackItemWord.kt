package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsPackItemWord(
    val id: Int,
    val transcription: String,
    val translation: String,
    val text: String,
    val voiceOver: String?,
    val description: List<String>?
)
