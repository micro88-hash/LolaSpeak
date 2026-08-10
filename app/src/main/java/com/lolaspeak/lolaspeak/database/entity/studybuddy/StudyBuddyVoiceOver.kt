package com.lolaspeak.lolaspeak.database.entity.studybuddy


data class StudyBuddyVoiceOver(
    val phraseType: String,
    val phrases: List<StudyBuddyVoiceOverVariant>
)
