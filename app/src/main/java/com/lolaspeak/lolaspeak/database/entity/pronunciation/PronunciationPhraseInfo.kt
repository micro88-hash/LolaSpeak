package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity( tableName = "pronunciation_phrase_info")
data class PronunciationPhraseInfo(
    @PrimaryKey
    val id: Int,
    val packId: Int?,
    val position: Int?,         // added from api
    val text: String,
    val coverImage: String?,
    val coverVideo: String?,
    val transcription: String,
    val audio: String?,
    val translation: String,
)
