package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn

import androidx.room.ColumnInfo

data class WordsToLearnItem(
    val description: List<String>?,
    val id: Int,
    val transcription: String,
    val translation: String,
    @ColumnInfo("voice_over")
    val voiceOver: String?,
    val word: String
)
