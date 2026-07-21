package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingResponse(
    @ColumnInfo("cefr_level")
    val cefrLevel: Int,
    val id: Int,
    @ColumnInfo("is_user_phrase_map")
    val isUserPhraseMap: List<Boolean>,
    val next: GrammarSpeakingPhrase,
    @ColumnInfo("next_practice")
    val nextPractice: GrammarNextPractice,
    val phrases: List<GrammarSpeakingPhrase>,
    val started: Boolean,
    @ColumnInfo("theory_id")
    val theoryId: Int?,
    val title: String,
    val topic: String,
    @ColumnInfo("total_phrases")
    val totalPhrases: Int,
    @ColumnInfo("total_phrases_count")
    val totalPhrasesCount: Int
)
