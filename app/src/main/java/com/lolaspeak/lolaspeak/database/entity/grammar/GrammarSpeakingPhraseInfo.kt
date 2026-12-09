package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContentKind

@Entity(
    tableName = "grammar_sp_info",
    indices = [Index("speakingId")]
)
data class GrammarSpeakingPhraseInfo(
    @PrimaryKey
    val id: Int,
    val speakingId: Int,
    val contentType: GrammarSpeakingPhraseContentKind,
    val isUsersPhrase: Boolean,
)

fun GrammarSpeakingPhrase.toEntity(speakingId: Int) =
    GrammarSpeakingPhraseInfo(
        id = id,
        speakingId = speakingId,
        contentType = contentType,
        isUsersPhrase = isUsersPhrase)