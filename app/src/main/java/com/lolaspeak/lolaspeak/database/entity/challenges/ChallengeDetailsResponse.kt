package com.lolaspeak.lolaspeak.database.entity.challenges

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElement

data class ChallengeDetailsResponse(
    @ColumnInfo("challenge_chat_ordering")
    val chats: List<ChallengeDetailsItem>,
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val started: Boolean,
    @ColumnInfo("transcription_elements")
    val transcriptionElements: List<TranscriptionElement>
)
