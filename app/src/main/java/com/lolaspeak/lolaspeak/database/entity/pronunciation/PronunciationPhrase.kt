package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class PronunciationPhrase(
    val audio: String?,
    val coverImage: String?,
    val coverVideo: String?,
    val id: Int,
    val progress: PronunciationProgress?,
    val text: String,
    val transcription: String,
    val translation: String
)
