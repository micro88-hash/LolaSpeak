package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class GrammarTestItem(
    @ColumnInfo("correct_answer")
    val correctAnswer: String,
    val id: Int,
    val options: List<GrammarTestItemOption>,
    val question: String,
    val type: GrammarTestItemType
)
