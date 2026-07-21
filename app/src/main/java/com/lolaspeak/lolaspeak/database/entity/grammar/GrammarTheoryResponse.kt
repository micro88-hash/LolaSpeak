package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarTheoryResponse(
    val id: Int,
    val data: String,
    @ColumnInfo("next_practice")
    val nextPractice: GrammarNextPractice
)
