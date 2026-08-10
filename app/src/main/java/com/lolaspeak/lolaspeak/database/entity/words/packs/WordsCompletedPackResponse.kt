package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsCompletedPackResponse(
    val completed: List<WordsProgressPackItem>,
    val practiceAvailable: Boolean,
    val secondsNextPractice: Long,
    val successTrainCount: Int
)
