package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic

@Entity(
    tableName = "grammar_program",
    indices = [Index("cefrLevel")]
)
data class GrammarProgram(
    @PrimaryKey
    val id: Int,
    val name: String,
    val cefrLevel: Int,          // added from api
    val position: Int,           // added from api
    val published: Boolean,      // added from api
    val locked: Boolean = false
)

fun GrammarProgram.toTopicModel(items: List<GrammarExercise>) = GrammarTopic(
    id = id,
    name = name,
    cefrLevel = cefrLevel,
    position = position,
    published = published,
    locked = locked,
    items = items,
    total = items.size,
    completed = items.count { it.state == GrammarExerciseState.COMPLETED }
)
