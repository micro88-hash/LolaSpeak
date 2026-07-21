package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsBuildInPack(
    @ColumnInfo("available_for_free")
    val availableForFree: Boolean,
    val cover: String?,
    @ColumnInfo("english_level")
    val englishLevel: String?,
    val id: Int,
    val position: Int,
    val progress: WordsPackProgress,
    val title: String,
    val translation: String,
    @ColumnInfo("words_count")
    val wordsCount: Int
)
