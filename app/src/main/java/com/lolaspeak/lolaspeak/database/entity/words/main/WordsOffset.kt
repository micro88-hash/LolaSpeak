package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsOffset(
    val id: Int,
    val title: String,
    val lowerOffset: Int,
    val upperOffset: Int?,
    val englishLevel: String?,
    val isCurrent: Boolean,
    val words: List<String>,
    val wordsCount: Int,
    val learned: Int,
    val isCompleted: Boolean,
) {
    val analyticsDifficulty: String
        get() = "$lowerOffset - ${upperOffset ?: 0}"
}
