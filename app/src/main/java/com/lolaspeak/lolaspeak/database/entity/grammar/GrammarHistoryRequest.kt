package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarHistoryRequest(
    @ColumnInfo("grammar_program")
    val grammarProgram: Int,
    @ColumnInfo("item_id")
    val itemId: Int,
    @ColumnInfo("item_type")
    val itemType: GrammarExerciseType
)
