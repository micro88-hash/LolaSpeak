package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.ColumnInfo

data class GrammarTopicResultRequest(
    @ColumnInfo("exercise_item")
    val exerciseItem: Int,
    @ColumnInfo("mistake_total")
    val mistakeTotal: Int?,
    @ColumnInfo("train_total")
    val trainTotal: Int
)
