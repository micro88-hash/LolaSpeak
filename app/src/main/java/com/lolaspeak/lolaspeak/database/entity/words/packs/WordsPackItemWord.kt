package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.ColumnInfo

data class WordsPackItemWord(
    val description: List<String>?,
    val id: Int,
    val text: String,
    val transcription: String,
    val translation: String,
    @ColumnInfo("voice_over")
    val voiceOver: String?
)
