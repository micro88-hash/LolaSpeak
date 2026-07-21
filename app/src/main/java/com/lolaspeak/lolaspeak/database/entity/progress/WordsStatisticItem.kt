package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class WordsStatisticItem(
    val amount: Int,
    @ColumnInfo("total_amount")
    val totalAmount: Int
)
