package com.lolaspeak.lolaspeak.networking.model.studybuddy

data class StudyBuddyPhrase(
    val audio: String,
    val id: Int,
    val localized: StudyBuddyLocalized,
    val text: String,
    val words: List<Integer>
)
