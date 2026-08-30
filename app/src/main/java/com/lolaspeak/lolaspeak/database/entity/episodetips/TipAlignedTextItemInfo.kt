package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem

@Entity(
    tableName = "tip_aligned_text_item_info",
    indices = [
        Index("segmentId")
    ]
)
data class TipAlignedTextItemInfo (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val segmentId: Int,                                  // Added for relation
    val start: Float,
    val end: Float,
    val word: String
)

fun TipAlignedTextItemInfo.toTipAlignedTextEntity() = AlignedTextItem(
    start = start,
    end = end,
    word = word
)