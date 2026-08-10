package com.lolaspeak.lolaspeak.database.entity.speak.aicontent


data class GeneratedAiContentItem(
    val id: Int,
    val started: Boolean,
    val completed: Boolean,
    val progress: GeneratedAiContentItemProgress,
    val ids: List<Int>?
)
