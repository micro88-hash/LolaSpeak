package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData

data class FullEpisodeInfoData(
    val id: Int,
    val name: String,
    val duration: Float,
    val video: String?,
    @SerializedName("native_video")
    val native_video: String?,
    val timeline: List<SegmentData>,
    @SerializedName("read_and_speak_only")
    val readAndSpeakOnly: Boolean,
    @SerializedName("original_sound_track")
    val originalSoundTrack: String?,
    @SerializedName("original_sound_track_without_native")
    val originalSoundTrackWithoutNative: String?,
    @SerializedName("course_id")
    val courseId: Int,
    @SerializedName("course_title")
    val courseTitle: String,
    val progress: EpisodeInfoProgress?,
    @SerializedName("tips_count")
    val tipsCount: Int,
)
