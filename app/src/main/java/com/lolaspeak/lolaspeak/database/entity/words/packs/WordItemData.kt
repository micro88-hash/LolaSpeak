package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "word_item_data")
data class WordItemData(
    @PrimaryKey
    val id: Int,
    val word: String,
    val translation: String? = "",
    val audio: String? = ""
)