package com.lolaspeak.lolaspeak.database.entity.practice

import androidx.room.ColumnInfo

data class EpisodeData(
    val id: Int,
    val name: String,
    val duration: Float,
    var video: String?,
    @ColumnInfo("native_video")
    var nativeVideo: String?,
    val timeline: List<SegmentData>,
    @ColumnInfo("read_and_speak_only")
    val readAndSpeakOnly: Boolean,
    @ColumnInfo("original_sound_track")
    val originalSoundTrack: String?,
    @ColumnInfo("original_sound_track_without_native")
    val originalSoundTrackWithoutNative: String?,
    @ColumnInfo("course_title")
    val courseTitle: String?,
    @ColumnInfo("course_episodes_count")
    val courseEpisodesCount: Int,
    @ColumnInfo("course_episodes_oscar_finished_count")
    val courseEpisodesOscarFinishedCount: Int,
    @ColumnInfo("last_oscar_quality")
    val lastOscarQuality: Float?,
)
