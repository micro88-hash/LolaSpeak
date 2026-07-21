package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingProgressResponse(
    val completed: Boolean,
    @ColumnInfo("next_answer")
    val nextAnswer: GrammarSpeakingPhrase,
    @ColumnInfo("next_phrases")
    val nextPhrases: List<GrammarSpeakingPhrase>
)
