package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.ColumnInfo

data class WordsInProgressPackResponse(
    @ColumnInfo("in_progress")
    val inProgress: List<WordsProgressPackItem>,
    @ColumnInfo("practice_available")
    val practiceAvailable: Boolean,
    @ColumnInfo("seconds_next_practice")
    val secondsNextPractice: Long,
    @ColumnInfo("success_train_count")
    val successTrainCount: Int
)
