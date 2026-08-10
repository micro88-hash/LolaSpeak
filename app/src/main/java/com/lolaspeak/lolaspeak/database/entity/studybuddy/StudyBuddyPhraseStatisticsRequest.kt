package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddyPhraseStatisticsRequest(
    val action: String,
    val attempts: Int?,
    val correct: Int,
    val phraseId: Int
)
