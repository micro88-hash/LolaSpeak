package com.lolaspeak.lolaspeak.database.entity.favorites


data class SentenceToWordsRequest(
    val sentence: String,
    val phraseId: Int?,
    val englishLevel: String?
)
