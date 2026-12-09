package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.google.gson.annotations.SerializedName

data class StudyBuddyPhraseStatisticsRequest(
    @SerializedName("phrase_id")
    val phraseId: Int,
    val action: String,
    val correct: Int,
    val attempts: Int?
)
