package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class ReadingChatPreviewProgress(
    @ColumnInfo("english_level")
    val englishLevel: String,
    @ColumnInfo("is_guided_speaking")
    val isGuidedSpeaking: Boolean,
    val quality: Float,
    val completed: Boolean
)
