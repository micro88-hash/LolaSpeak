package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData

@Entity(
    tableName = "tip_segment_pronunciation_data_info",
    indices = [
        Index(
            value = ["segmentId"],
            unique = true
        )
    ]
)
data class TipSegmentPronunciationDataInfo (
    @PrimaryKey
    val id: Int,
    val segmentId: Int,                                  // Added for relation
    val text: String,
    val transcription: String
)

fun TipSegmentPronunciationDataInfo.toTipSegmentPronunciationDataInfoEntity() = SegmentPronunciationData(
    id = id,
    text = text,
    transcription = transcription
)