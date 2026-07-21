package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.room.ColumnInfo

data class StudyBuddyWord(
    @ColumnInfo("from_progress")
    val fromProgress: Boolean,
    val id: Int,
    val localized: StudyBuddyLocalized,
    val synonyms: List<StudyBuddySynonym>,
    @ColumnInfo("voice_over")
    val voiceOver: String,
    val word: String
)
