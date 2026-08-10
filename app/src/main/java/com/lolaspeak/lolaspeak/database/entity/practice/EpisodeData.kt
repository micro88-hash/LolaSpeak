package com.lolaspeak.lolaspeak.database.entity.practice


data class EpisodeData(
    val id: Int,
    val name: String,
    val duration: Float,
    var video: String?,
    var nativeVideo: String?,
    val timeline: List<SegmentData>,
    val readAndSpeakOnly: Boolean,
    val originalSoundTrack: String?,
    val originalSoundTrackWithoutNative: String?,
    val courseTitle: String?,
    val courseEpisodesCount: Int,
    val courseEpisodesOscarFinishedCount: Int,
    val lastOscarQuality: Float?,
)
