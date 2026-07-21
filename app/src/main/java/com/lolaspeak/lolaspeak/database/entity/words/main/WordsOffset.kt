package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsOffset(
    val id: Int,
    val title: String,
    @ColumnInfo("lower_offset")
    val lowerOffset: Int,
    @ColumnInfo("upper_offset")
    val upperOffset: Int?,
    @ColumnInfo("english_level")
    val englishLevel: String?,
    @ColumnInfo("is_current")
    val isCurrent: Boolean,
    val words: List<String>,
    @ColumnInfo("words_count")
    val wordsCount: Int,
    val learned: Int,
    @ColumnInfo("is_completed")
    val isCompleted: Boolean,
) {
    val analyticsDifficulty: String
        get() = "$lowerOffset - ${upperOffset ?: 0}"
}
