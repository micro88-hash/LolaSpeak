package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.Embedded
import androidx.room.Relation

data class PronunciationPhrase(
    @Embedded
    val info: PronunciationPhraseInfo,
    @Relation(
        parentColumn = "id",
        entityColumn = "phraseId"
    )
    val progress: PronunciationProgress?
)
