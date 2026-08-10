package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsCompletedPackResponse(
    val completed: List<WordsProgressPackItem>,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean
)
