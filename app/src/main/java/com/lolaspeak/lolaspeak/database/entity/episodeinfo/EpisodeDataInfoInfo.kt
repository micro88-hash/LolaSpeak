package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "episode_data_info_info",
    indices = [Index("episodeId")]
)
data class EpisodeDataInfoInfo (
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val episodeId: Int,
    val name: String,
    val duration: Float,
    var video: String? = "",
    val readAndSpeakOnly: Boolean,
    val originalSoundTrack: String? = "",
    val originalSoundTrackWithoutNative: String? = "",
    val courseTitle: String? = "",
    val courseEpisodesCount: Int,
    val courseEpisodesOscarFinishedCount: Int,
    val lastOscarQuality: Float? = 0f,
    var nativeVideo: String? = "",
)