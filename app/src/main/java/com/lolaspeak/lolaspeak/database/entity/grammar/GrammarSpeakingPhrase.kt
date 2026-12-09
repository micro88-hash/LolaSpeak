package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase as GrammarSpeakingPhraseModel

data class GrammarSpeakingPhrase(
    @Embedded
    val phraseInfo: GrammarSpeakingPhraseInfo,

    @Relation(
        parentColumn = "id",
        entityColumn = "phraseId"
    )
    val content: GrammarSpeakingPhraseContent,

    @Relation(
        parentColumn = "id",
        entityColumn = "phraseId"
    )
    val progress: GrammarSpeakingPhraseProgress?
)

fun GrammarSpeakingPhrase.toModel() =
    GrammarSpeakingPhraseModel(
        id = phraseInfo.id,
        contentType = phraseInfo.contentType,
        isUsersPhrase = phraseInfo.isUsersPhrase,
        content = content.toModel(),
        progress = progress?.toModel()
    )