package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class GrammarTestItem(
    val correctAnswer: String,
    val id: Int,
    val options: List<GrammarTestItemOption>,
    val question: String,
    val type: GrammarTestItemType
)
