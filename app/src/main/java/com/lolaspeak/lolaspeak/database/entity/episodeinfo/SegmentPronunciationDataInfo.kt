package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "segment_pronunciation_data_info",
    indices = [
        Index(
            value = ["segmentId"],
            unique = true
        )
    ]
)
data class SegmentPronunciationDataInfo (
    @PrimaryKey
    val id: Int,
    val segmentId: Int,                                  // Added for relation
    val text: String,
    val transcription: String
)