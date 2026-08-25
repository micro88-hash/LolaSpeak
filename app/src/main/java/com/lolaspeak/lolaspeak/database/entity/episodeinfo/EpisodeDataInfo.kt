package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Embedded
import androidx.room.Relation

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