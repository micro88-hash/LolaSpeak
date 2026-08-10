package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsUserPackResponse(
    val data: List<WordsUserPackItem>,
    val practiceAvailable: Boolean,
    val secondsNextPractice: Long,
    val successTrainCount: Int
)
