package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddySynonym(
    val id: Int,
    val localized: StudyBuddyLocalized,
    val voiceOver: String,
    val word: String
)
