package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class LexicalTestItem(
    val id: Int,
    val type: LexicalTestItemType,
    val title: String,
    val image: String?,
    val images: List<String>?,
    val word: String?,
    val options: List<LexicalTestItemOption>?,
    val isPositive: Boolean?
)
