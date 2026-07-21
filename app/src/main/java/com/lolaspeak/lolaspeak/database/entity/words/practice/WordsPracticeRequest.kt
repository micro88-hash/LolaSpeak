package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

data class WordsPracticeRequest(
    @ColumnInfo("words_type")
    val wordsType: WordsCollectionKind? = null,
    @ColumnInfo("pack_id")
    val packId: Int? = null,
    val words: List<Int>? = null,
)
