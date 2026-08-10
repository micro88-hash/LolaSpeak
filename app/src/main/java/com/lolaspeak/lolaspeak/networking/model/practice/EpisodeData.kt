package com.lolaspeak.lolaspeak.networking.model.practice

import com.google.gson.annotations.SerializedName

data class EpisodeData(
    val id: Int,
    val name: String,
    val duration: Float,
    var video: String?,
    val timeline: List<SegmentData>,
    @SerializedName("read_and_speak_only")
    val readAndSpeakOnly: Boolean,
    @SerializedName("original_sound_track")
    val originalSoundTrack: String?,
    @SerializedName("original_sound_track_without_native")
    val originalSoundTrackWithoutNative: String?,
    @SerializedName("course_title")
    val courseTitle: String?,
    @SerializedName("course_episodes_count")
    val courseEpisodesCount: Int,
    @SerializedName("course_episodes_oscar_finished_count")
    val courseEpisodesOscarFinishedCount: Int,
    @SerializedName("last_oscar_quality")
    val lastOscarQuality: Float?,
    @SerializedName("native_video")
    var nativeVideo: String?,
)
