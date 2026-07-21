package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.ColumnInfo

data class WordsBuiltInPackResponse(
    val data: List<WordsBuiltInPackItem>,
    @ColumnInfo("practice_available")
    val practiceAvailable: Boolean,
    @ColumnInfo("seconds_next_practice")
    val secondsNextPractice: Long,
    @ColumnInfo("success_train_count")
    val successTrainCount: Int
)
