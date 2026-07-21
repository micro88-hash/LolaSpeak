package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsPackProgress(
    val completed: Int,
    @ColumnInfo("in_progress")
    val inProgress: Int,
    val total: Int
)
