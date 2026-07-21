package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.ColumnInfo

data class GrammarSpeakingProgressRequest(
    @ColumnInfo("recognized_string")
    val recognizedString: String,
    val quality: Int
)
