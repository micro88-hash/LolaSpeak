package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsUserPack(
    val emoji: String?,
    val id: Int,
    val progress: WordsPackProgress?,
    val title: String
)
