package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseProgress as GrammarSpeakingPhraseProgressModel
import java.util.Date

@Entity(tableName = "grammar_phrase_progress")
data class GrammarSpeakingPhraseProgress(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val phraseId: Int,
    val recognizedText: String,
    val quality: Int,
    val createdAt: Date = Date()
)

fun GrammarSpeakingPhraseProgress.toModel() =
    GrammarSpeakingPhraseProgressModel(
        id = id,
        phraseId = phraseId,
        recognizedText = recognizedText,
        quality = quality
    )

fun GrammarSpeakingProgressRequest.toEntity(phraseId: Int) =
    GrammarSpeakingPhraseProgress(
        phraseId = phraseId,
        recognizedText = recognizedString,
        quality = quality
    )
