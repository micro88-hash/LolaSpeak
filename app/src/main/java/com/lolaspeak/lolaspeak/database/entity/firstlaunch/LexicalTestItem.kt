package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class LexicalTestItem(
    val id: Int,
    val image: String?,
    val images: List<String>?,
    val isPositive: Boolean?,
    val options: List<LexicalTestItemOption>?,
    val title: String,
    val type: LexicalTestItemType,
    val word: String?
)
