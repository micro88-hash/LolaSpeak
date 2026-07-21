package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsUpdateDataResponse(
    val offsets: List<WordsOffset>,
    @ColumnInfo("success_train_count")
    val successTrainCount: Int,
    @ColumnInfo("total_completed")
    val totalCompleted: Int,
    @ColumnInfo("total_in_progress")
    val totalInProgress: Int,
    @ColumnInfo("total_today_completed")
    val totalTodayCompleted: Int,
    @ColumnInfo("total_today_in_progress")
    val totalTodayInProgress: Int,
    @ColumnInfo("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
