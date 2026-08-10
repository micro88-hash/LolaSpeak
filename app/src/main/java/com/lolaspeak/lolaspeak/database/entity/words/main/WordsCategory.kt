package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsCategory(
    val id: Int,
    val title: String,
    val position: Int,
    val translation: String,
    val availableForFree: Boolean,
    val packs: List<WordsBuildInPack>
)
