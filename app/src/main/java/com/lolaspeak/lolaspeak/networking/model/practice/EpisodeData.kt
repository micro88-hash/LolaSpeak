package com.lolaspeak.lolaspeak.networking.model.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class EpisodeData(
    @SerializedName("course_episodes_count")
    val courseEpisodesCount: Int,
    @SerializedName("course_episodes_oscar_finished_count")
    val courseEpisodesOscarFinishedCount: Int,
    @SerializedName("course_title")
    val courseTitle: String,
    val duration: Float,
    val id: Int,
    @SerializedName("last_oscar_quality")
    val lastOscarQuality: Float,
    val name: String,
    @SerializedName("original_sound_track")
    val originalSoundTrack: String,
    @SerializedName("original_sound_track_without_native")
    val originalSoundTrackWithoutNative: String,
    @SerializedName("read_and_speak_only")
    val readAndSpeakOnly: Boolean,
    val timeline: List<SegmentData>
)
