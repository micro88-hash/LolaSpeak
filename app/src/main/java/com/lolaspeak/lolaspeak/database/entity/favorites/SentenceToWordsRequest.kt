package com.lolaspeak.lolaspeak.database.entity.favorites

import androidx.room.ColumnInfo

data class SentenceToWordsRequest(
    val sentence: String,
    @ColumnInfo("phrase_id")
    val phraseId: Int?,
    @ColumnInfo("english_level")
    val englishLevel: String?
)
