package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_practice_item_data")
data class WordsPracticeItemData(
    @PrimaryKey
    val practiceItemId: Int,
    val sentence: String?,
    val correctId: Int,
    //val options: List<WordsPracticeItemOption>,
    val task: String?,
    val translation: String?,
    val word: String?,
    val audio: String?,
)
