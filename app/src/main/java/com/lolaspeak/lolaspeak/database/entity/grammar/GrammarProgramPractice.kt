package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType


@Entity(
    tableName = "grammar_program_practice",
    indices = [
        Index("programId", "exerciseId", "exerciseType", unique = true),
        Index("programId"),
        Index("exerciseId", "exerciseType")
    ])
data class GrammarProgramPractice(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val programId: Int,
    val exerciseId: Int,
    val exerciseType: GrammarExerciseType,
    val state: GrammarExerciseState,
    val nextPracticeId: Int? = null
)

fun GrammarProgramPractice.toModel() = GrammarExercise(
    id = exerciseId,
    type = exerciseType,
    state = state,
    started = false
)
