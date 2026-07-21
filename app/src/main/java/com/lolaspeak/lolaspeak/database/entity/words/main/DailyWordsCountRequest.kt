package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class DailyWordsCountRequest(
    @ColumnInfo("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
