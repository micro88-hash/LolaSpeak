package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class StudyBuddyLocalized(
    val text: String,
    @SerializedName("voice_over")
    val voiceOver: String
)
