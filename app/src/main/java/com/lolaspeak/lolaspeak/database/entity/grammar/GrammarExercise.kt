package com.lolaspeak.lolaspeak.database.entity.grammar


data class GrammarExercise(
    val id: Int,
    val type: GrammarExerciseType,
    val state: GrammarExerciseState,
    val started: Boolean
)
