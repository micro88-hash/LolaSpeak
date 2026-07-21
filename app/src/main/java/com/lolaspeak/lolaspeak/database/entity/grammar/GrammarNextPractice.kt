package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarNextPractice(
    @ColumnInfo("cefr_level")
    val cefrLevel: GrammarCefrLevel,
    val id: Int,
    val locked: Boolean,
    @ColumnInfo("program_id")
    val programId: Int,
    val started: Boolean,
    val state: GrammarExerciseState,
    val type: GrammarExerciseType
)
