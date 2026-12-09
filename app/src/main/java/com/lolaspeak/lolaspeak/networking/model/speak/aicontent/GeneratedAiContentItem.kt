package com.lolaspeak.lolaspeak.networking.model.speak.aicontent


data class GeneratedAiContentItem(
    val id: Int,
    val started: Boolean,
    val completed: Boolean,
    val progress: GeneratedAiContentItemProgress,
    val ids: List<Int>?
)
