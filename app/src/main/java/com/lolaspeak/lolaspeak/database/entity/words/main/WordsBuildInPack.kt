package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsBuildInPack(
    val id: Int,
    val title: String,
    val cover: String?,
    val position: Int,
    val translation: String,
    val wordsCount: Int,
    val progress: WordsPackProgress,
    val availableForFree: Boolean,
    val englishLevel: String?
)
