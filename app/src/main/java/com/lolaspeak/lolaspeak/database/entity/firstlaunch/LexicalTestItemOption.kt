package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class LexicalTestItemOption(
    val id: Int,
    val word: String?,
    val image: String?,
    val isCorrect: Boolean?,
    val correctPosition: Int?
)
