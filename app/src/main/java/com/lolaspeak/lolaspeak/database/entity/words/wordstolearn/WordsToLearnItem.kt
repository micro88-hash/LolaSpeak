package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class WordsToLearnItem(
    val description: List<String>?,
    val id: Int,
    val transcription: String,
    val translation: String,
    val voiceOver: String?,
    val word: String
)
