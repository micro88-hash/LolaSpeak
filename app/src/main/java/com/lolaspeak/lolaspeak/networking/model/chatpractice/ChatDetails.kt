package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class ChatDetails(
    val id: Int,
    @SerializedName("is_user_phrase_map")
    val isUserPhraseMap: List<Boolean>,
    val next: ChatPhrase,
    val partner: ChatDetailsPartner,
    val phrases: List<ChatPhrase>,
    val started: Boolean,
    val theme: String,
    val title: String,
    @SerializedName("total_phrases_count")
    val totalPhrasesCount: Int
)
