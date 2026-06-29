package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import java.util.List
data class FullEpisodeInfoData(
    @SerializedName("course_id")
    val courseId: Int,
    @SerializedName("course_title")
    val courseTitle: String,
    val duration: Float,
    val id: Int,
    val name: String,
    @SerializedName("native_video")
    val native_video: String,
    @SerializedName("original_sound_track")
    val originalSoundTrack: String,
    @SerializedName("original_sound_track_without_native")
    val originalSoundTrackWithoutNative: String,
    val progress: EpisodeInfoProgress,
    @SerializedName("read_and_speak_only")
    val readAndSpeakOnly: Boolean,
    val timeline: List<SegmentData>,
    @SerializedName("tips_count")
    val tipsCount: Int,
    val video: String
)
