package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "tip_data_info_info",
    indices = [Index("tipId")]
)
data class TipDataInfoInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tipId: Int,
    val name: String,
    val duration: Float,
    val video: String? = "",
    val completed: Boolean? = false             // after tip passed they should update.
)