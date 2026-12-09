package com.lolaspeak.lolaspeak.networking.model.journey

import com.google.gson.annotations.SerializedName

data class JourneyUnitItem(
    val id: Int,
    @SerializedName("item_id")
    val itemId: Int,
    val type: String,
    val state: String,
    @SerializedName("cover_image")
    val coverImage: String?,
    @SerializedName("cover_video")
    val coverVideo: String?,
    @SerializedName("large_preview_image")
    val largePreviewImage: String?,
    @SerializedName("large_preview_video")
    val largePreviewVideo: String?,
    @SerializedName("is_loscar_mode")
    val isLoscarMode: Boolean?,
    @SerializedName("course_id")
    val courseId: Int?,
    @SerializedName("english_level")
    val englishLevel: String?,
    @SerializedName("is_guided_speaking")
    val isGuidedSpeaking: Boolean?,
    val started: Boolean?,
    @SerializedName("use_read_and_speak_mode")
    val useReadAndSpeakMode: Boolean?,
    @SerializedName("improve_episodes_pronunciation")
    val improveEpisodesPronunciation: Boolean?
)
