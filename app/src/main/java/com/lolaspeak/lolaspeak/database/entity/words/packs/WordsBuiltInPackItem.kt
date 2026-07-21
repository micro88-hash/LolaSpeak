package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.ColumnInfo

data class WordsBuiltInPackItem(
    val completed: Boolean,
    val id: Int,
    @ColumnInfo("mistake_total")
    val mistakeTotal: Int,
    val pack: Int,
    val position: Int,
    @ColumnInfo("train_total")
    val trainTotal: Int,
    val word: WordsPackItemWord
)
