package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class SpeakResponse(
    val chats: List<SpeakReadingChat>,
    val courses: List<Course>,
    @SerializedName("free_speaking")
    val freeSpeaking: FreeSpeakingData,
    val position: List<String>,
    val pronunciation: List<PhrasePack>
)
