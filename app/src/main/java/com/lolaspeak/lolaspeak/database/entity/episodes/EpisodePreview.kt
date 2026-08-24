package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Embedded
import androidx.room.Relation


data class EpisodePreview(
    @Embedded
    val episodesInfo: EpisodeInfo,
    @Relation(
        parentColumn = "id",
        entityColumn = "episodeId"
    )
    val progress: EpisodeProgress? = null,
)
