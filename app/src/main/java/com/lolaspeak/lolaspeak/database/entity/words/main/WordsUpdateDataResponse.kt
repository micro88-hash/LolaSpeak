package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsUpdateDataResponse(
    val offsets: List<WordsOffset>,
    val successTrainCount: Int,
    val totalCompleted: Int,
    val totalInProgress: Int,
    val totalTodayCompleted: Int,
    val totalTodayInProgress: Int,
    val unspeakableWordsCount: Int
)
