package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Embedded
import androidx.room.Relation

data class EpisodeInfoData(
    @Embedded
    val episodeInfoData: EpisodeInfoDataInfo,
    @Relation(
        entity = EpisodeInfoProgressInfo::class,
        parentColumn = "episodeId",
        entityColumn = "episodeId"
    )
    val progress: EpisodeInfoProgress?
)
