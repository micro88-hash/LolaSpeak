package com.lolaspeak.lolaspeak.networking.model.studybuddy

data class StudyBuddyPhrase(
    val id: Int,
    val text: String,
    val audio: String,
    val localized: StudyBuddyLocalized,
    val words: List<Integer>
)
