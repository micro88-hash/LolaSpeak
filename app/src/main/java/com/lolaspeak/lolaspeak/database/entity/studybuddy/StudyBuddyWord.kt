package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddyWord(
    val fromProgress: Boolean,
    val id: Int,
    val localized: StudyBuddyLocalized,
    val synonyms: List<StudyBuddySynonym>,
    val voiceOver: String,
    val word: String
)
