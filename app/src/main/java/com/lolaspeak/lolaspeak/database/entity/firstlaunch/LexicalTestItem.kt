package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class LexicalTestItem(
    val id: Int,
    val image: String?,
    val images: List<String>?,
    @ColumnInfo("is_positive")
    val isPositive: Boolean?,
    val options: List<LexicalTestItemOption>?,
    val title: String,
    val type: LexicalTestItemType,
    val word: String?
)
