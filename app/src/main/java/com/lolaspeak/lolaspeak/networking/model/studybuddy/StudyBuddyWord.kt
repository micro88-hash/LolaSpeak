package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.google.gson.annotations.SerializedName

data class StudyBuddyWord(
    val id: Int,
    val word: String,
    @SerializedName("voice_over")
    val voiceOver: String,
    val localized: StudyBuddyLocalized,
    @SerializedName("from_progress")
    val fromProgress: Boolean,
    val synonyms: List<StudyBuddySynonym>
)
