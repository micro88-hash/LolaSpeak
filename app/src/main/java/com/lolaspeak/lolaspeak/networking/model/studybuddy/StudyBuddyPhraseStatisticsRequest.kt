package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class StudyBuddyPhraseStatisticsRequest(
    val action: String,
    val attempts: Integer,
    val correct: Int,
    @SerializedName("phrase_id")
    val phraseId: Int
)
