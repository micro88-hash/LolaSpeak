package com.lolaspeak.lolaspeak.database.entity.episodeinfo

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Relation

@Entity(tableName = "segment_data_info")
data class SegmentDataInfo (
    @Embedded
    val segmentDataInfoInfo: SegmentDataInfoInfo,
    @Relation(
        parentColumn = "id",
        entityColumn = "segmentId"
    )
    val alignedText: List<AlignedTextItemInfo>? = emptyList(),

    @Relation(
        parentColumn = "id",
        entityColumn = "segmentId"
    )
    val prounciation: SegmentPronunciationDataInfo?
)