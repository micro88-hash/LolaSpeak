package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoProgressInfo


data class EpisodePreview(
    @Embedded
    val episodesInfo: EpisodeInfo,
    @Relation(
        parentColumn = "id",
        entityColumn = "episodeId"
    )
    val progress: EpisodeInfoProgressInfo? = null,
)
