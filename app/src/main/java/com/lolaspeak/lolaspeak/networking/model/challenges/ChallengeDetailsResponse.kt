package com.lolaspeak.lolaspeak.networking.model.challenges

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import java.util.List
data class ChallengeDetailsResponse(
    @SerializedName("challenge_chat_ordering")
    val chats: List<ChallengeDetailsItem>,
    val cover: String,
    val description: String,
    val id: Int,
    val name: String,
    val started: Boolean,
    @SerializedName("transcription_elements")
    val transcriptionElements: List<TranscriptionElement>
)
