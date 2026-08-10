package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsUserPack(
    val id: Int,
    val title: String,
    val emoji: String?,
    val progress: WordsPackProgress?
)
