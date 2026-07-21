package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingPhraseProgress(
    val id: Int,
    @ColumnInfo("phrase_id")
    val phraseId: Int,
    val quality: Int,
    @ColumnInfo("recognized_text")
    val recognizedText: String
)
