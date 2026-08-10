package com.lolaspeak.lolaspeak.database.entity.challenges

import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElement

data class ChallengeDetailsResponse(
    val chats: List<ChallengeDetailsItem>,
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val started: Boolean,
    val transcriptionElements: List<TranscriptionElement>
)
