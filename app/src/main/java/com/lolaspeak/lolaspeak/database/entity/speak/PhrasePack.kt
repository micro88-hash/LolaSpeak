package com.lolaspeak.lolaspeak.database.entity.speak


data class PhrasePack(
    val id: Int,
    val title: String,
    val description: String?,
    val cover: String?,
    val categories: List<Int>,
    val level: String,
    val phrasesCount: Int,
    val completedPhrasesCount: Int,
    val available: Boolean,
    val completed: Boolean
)
