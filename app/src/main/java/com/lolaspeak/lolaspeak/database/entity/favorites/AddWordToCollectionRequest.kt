package com.lolaspeak.lolaspeak.database.entity.favorites

import androidx.room.ColumnInfo

data class AddWordToCollectionRequest(
    @ColumnInfo("word_id")
    val wordId: Int
)
