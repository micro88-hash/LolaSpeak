package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsBuiltInPackResponse(
    val data: List<WordsBuiltInPackItem>,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean
)
