package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarNextPractice

data class AiGenerateGrammarSpeakingResponse(
    val available: Boolean,
    val data: GrammarNextPractice,
    @ColumnInfo("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int
)
