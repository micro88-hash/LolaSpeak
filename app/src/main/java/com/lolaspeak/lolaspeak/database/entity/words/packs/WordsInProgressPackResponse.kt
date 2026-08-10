package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsInProgressPackResponse(
    val inProgress: List<WordsProgressPackItem>,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean
)
