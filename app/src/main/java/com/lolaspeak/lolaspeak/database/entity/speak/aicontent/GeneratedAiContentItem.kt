package com.lolaspeak.lolaspeak.database.entity.speak.aicontent


data class GeneratedAiContentItem(
    val completed: Boolean,
    val id: Int,
    val ids: List<Int>?,
    val progress: GeneratedAiContentItemProgress,
    val started: Boolean
)
