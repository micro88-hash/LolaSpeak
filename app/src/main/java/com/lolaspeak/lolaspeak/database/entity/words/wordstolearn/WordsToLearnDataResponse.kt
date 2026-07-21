package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn

import androidx.room.ColumnInfo

data class WordsToLearnDataResponse(
    val data: List<WordsToLearnItem>,
    @ColumnInfo("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
