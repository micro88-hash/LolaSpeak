package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.room.ColumnInfo

data class StudyBuddyVoiceOver(
    @ColumnInfo("phrase_type")
    val phraseType: String,
    val phrases: List<StudyBuddyVoiceOverVariant>
)
