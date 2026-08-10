package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import com.lolaspeak.lolaspeak.database.entity.practice.SegmentData

data class FullEpisodeInfoData(
    val id: Int,
    val name: String,
    val duration: Float,
    val video: String?,
    val native_video: String?,
    val timeline: List<SegmentData>,
    val readAndSpeakOnly: Boolean,
    val originalSoundTrack: String?,
    val originalSoundTrackWithoutNative: String?,
    val courseId: Int,
    val courseTitle: String,
    val progress: EpisodeInfoProgress?,
    val tipsCount: Int,
)
