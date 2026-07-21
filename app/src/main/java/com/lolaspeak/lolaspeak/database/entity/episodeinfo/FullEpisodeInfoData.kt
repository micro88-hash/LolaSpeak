package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentData

data class FullEpisodeInfoData(
    val id: Int,
    val name: String,
    val duration: Float,
    val video: String?,
    @ColumnInfo("native_video")
    val native_video: String?,
    val timeline: List<SegmentData>,
    @ColumnInfo("read_and_speak_only")
    val readAndSpeakOnly: Boolean,
    @ColumnInfo("original_sound_track")
    val originalSoundTrack: String?,
    @ColumnInfo("original_sound_track_without_native")
    val originalSoundTrackWithoutNative: String?,
    @ColumnInfo("course_id")
    val courseId: Int,
    @ColumnInfo("course_title")
    val courseTitle: String,
    val progress: EpisodeInfoProgress?,
    @ColumnInfo("tips_count")
    val tipsCount: Int,
)
