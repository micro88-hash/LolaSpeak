package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsBuildInPack(
    val availableForFree: Boolean,
    val cover: String?,
    val englishLevel: String?,
    val id: Int,
    val position: Int,
    val progress: WordsPackProgress,
    val title: String,
    val translation: String,
    val wordsCount: Int
)
