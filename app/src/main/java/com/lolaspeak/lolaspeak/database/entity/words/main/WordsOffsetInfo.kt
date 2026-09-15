package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.lolaspeak.lolaspeak.database.entity.words.WordsConverters


@Entity(tableName = "words_offset_info")
@TypeConverters(WordsConverters::class)
data class WordsOffsetInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val wordsPackId: Int,
    val title: String,
    val lowerOffset: Int,
    val upperOffset: Int? = -1,
    val englishLevel: String? = "",
    val isCurrent: Boolean,
    val words: List<String>,
    val wordsCount: Int,
    val learned: Int,
    val isCompleted: Boolean,
) {
    val analyticsDifficulty: String
        get() = "$lowerOffset - ${upperOffset ?: 0}"
}
