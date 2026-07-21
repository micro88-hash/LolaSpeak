package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarProgramResponse(
    @ColumnInfo("last_level")
    val lastLevel: Int?,
    val data: List<GrammarLevel>
)
