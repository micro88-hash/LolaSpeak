package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.ColumnInfo

data class WordsProgressPackItem(
    val completed: Boolean,
    val description: List<String>?,
    val id: Int,
    @ColumnInfo("mistake_total")
    val mistakeTotal: Int,
    @ColumnInfo("train_total")
    val trainTotal: Int,
    val transcription: String,
    val translation: String,
    @ColumnInfo("voice_over")
    val voiceOver: String?,
    val word: String
)
