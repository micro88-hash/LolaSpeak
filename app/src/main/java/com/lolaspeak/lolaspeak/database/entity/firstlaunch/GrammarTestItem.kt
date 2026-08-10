package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class GrammarTestItem(
    val id: Int,
    val type: GrammarTestItemType,
    val question: String,
    val options: List<GrammarTestItemOption>,
    val correctAnswer: String
)
