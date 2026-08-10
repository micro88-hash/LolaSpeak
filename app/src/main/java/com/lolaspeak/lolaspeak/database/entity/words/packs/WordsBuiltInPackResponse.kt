package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsBuiltInPackResponse(
    val data: List<WordsBuiltInPackItem>,
    val practiceAvailable: Boolean,
    val secondsNextPractice: Long,
    val successTrainCount: Int
)
