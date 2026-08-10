package com.lolaspeak.lolaspeak.database.entity.studybuddy

data class StudyBuddyPhrase(
    val id: Int,
    val text: String,
    val audio: String,
    val localized: StudyBuddyLocalized,
    val words: List<Integer>
)
