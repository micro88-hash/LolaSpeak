package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.TipAlignedTextItemInfo

data class TipSegmentDataInfo(
    @Embedded
    val segmentDataInfoInfo: TipSegmentDataInfoInfo,

    @Relation(
        parentColumn = "id",
        entityColumn = "segmentId"
    )
    val alignedText: List<TipAlignedTextItemInfo>? = emptyList(),

    @Relation(
        parentColumn = "id",
        entityColumn = "segmentId"
    )
    val pronunciation: TipSegmentPronunciationDataInfo?
)