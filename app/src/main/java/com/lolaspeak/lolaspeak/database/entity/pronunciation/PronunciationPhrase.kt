package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.ColumnInfo

data class PronunciationPhrase(
    val audio: String?,
    @ColumnInfo("cover_image")
    val coverImage: String?,
    @ColumnInfo("cover_video")
    val coverVideo: String?,
    val id: Int,
    val progress: PronunciationProgress?,
    val text: String,
    val transcription: String,
    val translation: String
)
