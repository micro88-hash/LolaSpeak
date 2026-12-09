package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.String
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContent as GrammarSpeakingPhraseContentModel
@Entity(tableName = "grammar_sp_content")
data class GrammarSpeakingPhraseContent(
    @PrimaryKey
    val phraseId: Int,
    val englishSentence: String,
    val textLocalized: String,
    val textSource: String,
    val textToShow: String
)

fun GrammarSpeakingPhraseContent.toModel() =
    GrammarSpeakingPhraseContentModel(
        englishSentence = englishSentence,
        textLocalized = textLocalized,
        textSource = textSource,
        textToShow = textToShow,
    )

fun GrammarSpeakingPhraseContentModel.toEntity(phraseId: Int) =
    GrammarSpeakingPhraseContent(
        phraseId = phraseId,
        englishSentence = englishSentence,
        textLocalized = textLocalized,
        textSource = textSource,
        textToShow = textToShow
    )
