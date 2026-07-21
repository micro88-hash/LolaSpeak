package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingCompareRequest(
    @ColumnInfo("user_sentence")
    val userSentence: String
)
