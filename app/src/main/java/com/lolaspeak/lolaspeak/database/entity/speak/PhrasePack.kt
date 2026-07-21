package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class PhrasePack(
    val available: Boolean,
    val categories: List<Int>,
    val completed: Boolean,
    @ColumnInfo("completed_phrases_count")
    val completedPhrasesCount: Int,
    val cover: String?,
    val description: String?,
    val id: Int,
    val level: String,
    @ColumnInfo("phrases_count")
    val phrasesCount: Int,
    val title: String
)
