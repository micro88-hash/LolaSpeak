package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Entity

@Entity(tableName = "words_practice_item_option",
    primaryKeys = ["practiceItemId", "id"],
)
data class WordsPracticeItemOption(
    val id: Int,
    val word: String,
    val translation: String?,
    val audio: String?,
    val practiceItemId: Int,
)
