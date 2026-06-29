package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.gson.annotations.SerializedName
data class ChatPhrase(
    val content: ChatPhraseContent,
    @SerializedName("content_type")
    val contentType: String,
    val id: Int,
    @SerializedName("is_users_phrase")
    val isUserPhrase: Boolean,
    @SerializedName("max_microphone_duration_millis")
    val maxMicrophoneDurationMillis: Integer,
    val progress: ChatPhraseProgress,
    val pronunciation: Pronunciation,
    val id: Int
)
