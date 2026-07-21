package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.room.ColumnInfo

data class StudyBuddyVoiceOverVariant(
    val text: String,
    @ColumnInfo("voice_over")
    val voiceOver: String
)
