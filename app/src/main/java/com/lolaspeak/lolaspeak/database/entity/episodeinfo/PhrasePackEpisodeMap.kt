package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity( tableName = "phrase_pack_episode_map")
data class PhrasePackEpisodeMap(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val packId: Int,
    val episodeId: Int
)
