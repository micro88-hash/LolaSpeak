package com.lolaspeak.lolaspeak.database.entity.words

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "words_selected_word_info",
    indices = [Index("consumed")]
)
data class WordsSelectedWordInfo(
    @PrimaryKey
    val wordId: Int,
    val skipped: Boolean,
    val consumed: Boolean
)
