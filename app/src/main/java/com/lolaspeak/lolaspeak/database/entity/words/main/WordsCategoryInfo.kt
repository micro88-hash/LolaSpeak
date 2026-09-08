package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_category_info")
data class WordsCategoryInfo (
    @PrimaryKey
    val id: Int,
    val packId: Int,
    val title: String,
    val position: Int,
    val translation: String,
    val availableForFree: Boolean,
)