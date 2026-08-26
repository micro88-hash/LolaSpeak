package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData

data class EpisodeDataInfo(
    @Embedded
    val episodeDataInfo: EpisodeDataInfoInfo,
    @Relation(
        entity = SegmentDataInfoInfo::class,
        parentColumn = "episodeId",
        entityColumn = "episodeId"
    )
    val timeLine: List<SegmentDataInfo>
)

fun EpisodeDataInfo.toEpisodeDataInfoEntity(timeLine: List<SegmentData>) = EpisodeData(
    id = episodeDataInfo.episodeId,
    name = episodeDataInfo.name,
    duration = episodeDataInfo.duration,
    video = episodeDataInfo.video,
    readAndSpeakOnly = episodeDataInfo.readAndSpeakOnly,
    originalSoundTrack = episodeDataInfo.originalSoundTrack,
    originalSoundTrackWithoutNative = episodeDataInfo.originalSoundTrackWithoutNative,
    courseTitle = episodeDataInfo.courseTitle,
    courseEpisodesCount = episodeDataInfo.courseEpisodesCount,
    courseEpisodesOscarFinishedCount = episodeDataInfo.courseEpisodesOscarFinishedCount,
    lastOscarQuality = episodeDataInfo.lastOscarQuality,
    nativeVideo = episodeDataInfo.nativeVideo,
    timeline = timeLine
)