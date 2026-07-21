package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.media3.common.MimeTypes
import androidx.room.ColumnInfo

data class WordsPracticeItemData(
    val audio: String?,
    @ColumnInfo("correct_id")
    val correctId: Int,
    val options: List<WordsPracticeItemOption>,
    val sentence: String?,
    val task: String?,
    val translation: String?,
    val word: String?
)
