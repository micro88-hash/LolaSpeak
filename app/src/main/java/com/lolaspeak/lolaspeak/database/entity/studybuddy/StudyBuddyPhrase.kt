package com.lolaspeak.lolaspeak.database.entity.studybuddy

import androidx.media3.common.MimeTypes

data class StudyBuddyPhrase(
    val audio: String,
    val id: Int,
    val localized: StudyBuddyLocalized,
    val text: String,
    val words: List<Integer>
)
