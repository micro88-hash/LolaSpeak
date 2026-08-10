package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsInProgressPackResponse(
    val inProgress: List<WordsProgressPackItem>,
    val practiceAvailable: Boolean,
    val secondsNextPractice: Long,
    val successTrainCount: Int
)
