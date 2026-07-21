package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.ColumnInfo

data class WordsUserPackItem(
    val completed: Boolean,
    @ColumnInfo("is_available_for_practice")
    val isAvailableForPractice: Boolean,
    @ColumnInfo("mistake_total")
    val mistakeTotal: Int,
    @ColumnInfo("train_total")
    val trainTotal: Int,
    val word: WordsPackItemWord
)
