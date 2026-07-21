package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.ColumnInfo

data class WordsPracticeResultRequest(
    @ColumnInfo("mistake_total")
    val mistakeTotal: Int?,
    @ColumnInfo("train_total")
    val trainTotal: Int,
    val word: Int
)
