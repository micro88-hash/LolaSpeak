package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgressInfo


data class EpisodeInfoProgress(
    @Embedded
    val episodeInfoProgress: EpisodeInfoProgressInfo,
    @Relation(
        parentColumn = "episodeId",
        entityColumn = "episodeInfoProgressId"
    )
    val segmentsProgress: List<SegmentProgressInfo>?
)
