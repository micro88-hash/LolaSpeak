package com.lolaspeak.lolaspeak.database.entity.speak


data class ReadingChatPreviewProgress(
    val englishLevel: String,
    val isGuidedSpeaking: Boolean,
    val quality: Float,
    val completed: Boolean
)
