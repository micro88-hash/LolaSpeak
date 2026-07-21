package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.room.ColumnInfo

data class StudyBuddyLocalized(
    val text: String,
    @ColumnInfo("voice_over")
    val voiceOver: String
)
