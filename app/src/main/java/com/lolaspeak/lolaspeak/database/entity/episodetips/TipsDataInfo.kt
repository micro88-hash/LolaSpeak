package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "tips_data_info",
    indices = [Index("episodeId")]
)
class TipsDataInfo (
    @PrimaryKey
    val id:Int,
    val episodeId: Int,
    val episodeName: String? = null,
    // combine TipsNextVideo here
    val name: String? = "",       // TipsNextVideo's name
    val packTitle: String? = "",       // TipsNextVideo's packTitle
    val coverImage: String? = ""       // TipsNextVideo's coverImage
)