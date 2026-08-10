package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsCategory(
    val availableForFree: Boolean,
    val id: Int,
    val packs: List<WordsBuildInPack>,
    val position: Int,
    val title: String,
    val translation: String
)
