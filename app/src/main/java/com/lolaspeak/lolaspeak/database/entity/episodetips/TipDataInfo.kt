package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfo
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

data class TipDataInfo(
    @Embedded
    val tipDataInfo: TipDataInfoInfo,
    @Relation(
        entity = TipSegmentDataInfoInfo::class,
        parentColumn = "tipId",
        entityColumn = "tipId"
    )
    val timeLine: List<TipSegmentDataInfo>
)

fun TipDataInfo.toTipDataInfoEntity(timeLine: List<SegmentData>) = TipData(
    id = tipDataInfo.tipId,
    name = tipDataInfo.name,
    duration = tipDataInfo.duration,
    video = tipDataInfo.video,
    timeline = timeLine
)