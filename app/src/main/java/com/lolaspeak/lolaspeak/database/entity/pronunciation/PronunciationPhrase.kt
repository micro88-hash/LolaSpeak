package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class PronunciationPhrase(
    val id: Int,
    val text: String,
    val coverImage: String?,
    val coverVideo: String?,
    val transcription: String,
    val audio: String?,
    val translation: String,
    val progress: PronunciationProgress?
)
