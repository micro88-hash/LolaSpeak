package com.lolaspeak.lolaspeak.database.entity.speak


data class PhrasePack(
    val available: Boolean,
    val categories: List<Int>,
    val completed: Boolean,
    val completedPhrasesCount: Int,
    val cover: String?,
    val description: String?,
    val id: Int,
    val level: String,
    val phrasesCount: Int,
    val title: String
)
