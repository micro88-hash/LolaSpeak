package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.room.ColumnInfo

data class StudyBuddyPhraseStatisticsRequest(
    val action: String,
    val attempts: Int?,
    val correct: Int,
    @ColumnInfo("phrase_id")
    val phraseId: Int
)
