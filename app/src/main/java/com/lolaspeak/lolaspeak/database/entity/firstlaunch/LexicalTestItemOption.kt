package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class LexicalTestItemOption(
    @ColumnInfo("correct_position")
    val correctPosition: Int?,
    val id: Int,
    val image: String?,
    @ColumnInfo("is_correct")
    val isCorrect: Boolean?,
    val word: String?
)
