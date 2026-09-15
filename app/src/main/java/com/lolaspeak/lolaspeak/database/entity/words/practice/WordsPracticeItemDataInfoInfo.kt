package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_practice_item_data_info")
data class WordsPracticeItemDataInfoInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val correctId: Int,
    val sentence: String? = "",
    val translation: String? = "",
    val audio: String? = "",
    val word: String? = "",
)