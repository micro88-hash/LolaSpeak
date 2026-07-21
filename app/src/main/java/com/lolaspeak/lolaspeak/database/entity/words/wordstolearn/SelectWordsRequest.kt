package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn

import androidx.room.ColumnInfo

data class SelectWordsRequest(
    @ColumnInfo("prepare_batch")
    val prepareBatch: Boolean,
    val words: List<WordSelectionAnswer>
)
