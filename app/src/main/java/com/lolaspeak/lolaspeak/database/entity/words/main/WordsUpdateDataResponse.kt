package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsUpdateDataResponse(
    val totalCompleted: Int,
    val totalTodayCompleted: Int,
    val totalInProgress: Int,
    val totalTodayInProgress: Int,
    val unspeakableWordsCount: Int,
    val successTrainCount: Int,
    val offsets: List<WordsOffsetInfo>
)
