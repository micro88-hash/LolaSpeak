package com.lolaspeak.lolaspeak.database.entity.challenges

import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElementInfo

data class ChallengeDetailsResponse(
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val started: Boolean,
    val chats: List<ChallengeDetailsItem>,
    val transcriptionElements: List<TranscriptionElementInfo>
)
