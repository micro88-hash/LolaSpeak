package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_practice_item_option_info")
data class WordsPracticeItemOptionInfo(
    @PrimaryKey
    val id: Int,
    val correctId: Int,
    val word: String,
    val translation: String? = "",
    val audio: String? = "",
)
