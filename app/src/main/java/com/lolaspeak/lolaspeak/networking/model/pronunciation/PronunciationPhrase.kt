package com.lolaspeak.lolaspeak.networking.model.pronunciation

import com.google.gson.annotations.SerializedName

data class PronunciationPhrase(
    val id: Int,
    val text: String,
    val position: Int?,             // added from api
    @SerializedName("cover_image")
    val coverImage: String?,
    @SerializedName("cover_video")
    val coverVideo: String?,
    val transcription: String,
    val audio: String?,
    val translation: String,
    val progress: PronunciationProgress?
)
