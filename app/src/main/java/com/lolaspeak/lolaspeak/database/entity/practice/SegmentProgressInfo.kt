package com.lolaspeak.lolaspeak.database.entity.practice

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress

@Entity(
    tableName = "segment_progress_info",
    indices = [
        Index(value = ["episodeInfoProgressId"])
    ]
)
data class SegmentProgressInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val episodeInfoProgressId: Int,
    val segmentId: Int,
    var file: String? = null,
    var recognizedText: String = "",
    val quality: Float = 0f,
)
fun SegmentProgressInfo.toSegmentProgressEntity() = SegmentProgress(
    segmentId = segmentId,
    file = file,
    recognizedText = recognizedText,
    quality = quality
)