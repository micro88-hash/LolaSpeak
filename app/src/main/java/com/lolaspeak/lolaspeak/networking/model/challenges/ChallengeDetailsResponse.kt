package com.lolaspeak.lolaspeak.networking.model.challenges

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement

data class ChallengeDetailsResponse(
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val started: Boolean,
    @SerializedName("challenge_chat_ordering")
    val chats: List<ChallengeDetailsItem>,
    @SerializedName("transcription_elements")
    val transcriptionElements: List<TranscriptionElement>
)
