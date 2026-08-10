package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddyWord(
    val id: Int,
    val word: String,
    val voiceOver: String,
    val localized: StudyBuddyLocalized,
    val fromProgress: Boolean,
    val synonyms: List<StudyBuddySynonym>
)
