package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class WordsToLearnItem(
    val id: Int,
    val word: String,
    val transcription: String,
    val translation: String,
    val description: List<String>?,
    val voiceOver: String?
)
