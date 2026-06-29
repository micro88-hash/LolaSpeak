package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.gson.annotations.SerializedName
data class JourneyUnitItem(
    @SerializedName("course_id")
    val courseId: Integer,
    @SerializedName("cover_image")
    val coverImage: String,
    @SerializedName("cover_video")
    val coverVideo: String,
    @SerializedName("english_level")
    val englishLevel: String,
    val id: Int,
    @SerializedName("improve_episodes_pronunciation")
    val improveEpisodesPronunciation: Boolean,
    @SerializedName("is_guided_speaking")
    val isGuidedSpeaking: Boolean,
    @SerializedName("is_loscar_mode")
    val isLoscarMode: Boolean,
    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    val itemId: Int,
    @SerializedName("large_preview_image")
    val largePreviewImage: String,
    @SerializedName("large_preview_video")
    val largePreviewVideo: String,
    val started: Boolean,
    val state: String,
    val type: String,
    @SerializedName("use_read_and_speak_mode")
    val useReadAndSpeakMode: Boolean
)
