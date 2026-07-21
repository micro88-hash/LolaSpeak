package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsCategory(
    @ColumnInfo("available_for_free")
    val availableForFree: Boolean,
    val id: Int,
    val packs: List<WordsBuildInPack>,
    val position: Int,
    val title: String,
    val translation: String
)
