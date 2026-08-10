package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse

@Entity(tableName = "grammar_speaking")
data class GrammarSpeaking(
    @PrimaryKey
    val id: Int,
    val title: String,
    val topic: String,
    val cefrLevel: Int,
    val theoryId: Int?,
)

fun GrammarSpeakingResponse.toEntity(): GrammarSpeaking {
    return GrammarSpeaking(
        id = id, title = title, topic = topic, cefrLevel = cefrLevel, theoryId = theoryId)
}
