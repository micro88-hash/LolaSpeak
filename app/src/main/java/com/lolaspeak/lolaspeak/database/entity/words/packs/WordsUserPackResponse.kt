package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsUserPackResponse(
    val data: List<WordsUserPackItem>,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean
)
