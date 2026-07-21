package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.room.ColumnInfo

data class StudyBuddySynonym(
    val id: Int,
    val localized: StudyBuddyLocalized,
    @ColumnInfo("voice_over")
    val voiceOver: String,
    val word: String
)
