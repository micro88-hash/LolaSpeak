package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddySynonym(
    val id: Int,
    val word: String,
    val voiceOver: String,
    val localized: StudyBuddyLocalized
)
