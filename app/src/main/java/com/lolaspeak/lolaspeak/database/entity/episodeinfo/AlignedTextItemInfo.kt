package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "aligned_text_item_info",
    indices = [
        Index("segmentId")
    ]
)
data class AlignedTextItemInfo (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val segmentId: Int,                                  // Added for relation
    val start: Float,
    val end: Float,
    val word: String
)