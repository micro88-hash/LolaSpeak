package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarLevel(
    val completed: Int,
    val data: List<GrammarTopic>,
    val id: Int,
    @ColumnInfo("last_program")
    val lastProgram: Int?,
    val name: String,
    val total: Int
)
