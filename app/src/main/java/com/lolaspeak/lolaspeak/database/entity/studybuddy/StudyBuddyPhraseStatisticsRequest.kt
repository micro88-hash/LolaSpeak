package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddyPhraseStatisticsRequest(
    val phraseId: Int,
    val action: String,
    val correct: Int,
    val attempts: Int?
)
