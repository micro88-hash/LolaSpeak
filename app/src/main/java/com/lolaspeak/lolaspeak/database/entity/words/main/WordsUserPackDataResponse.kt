package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsUserPackDataResponse(
    val ok: Boolean,
    @ColumnInfo("category_id")
    val categoryId: Int
)
