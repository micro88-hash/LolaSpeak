package com.lolaspeak.lolaspeak.database.entity.episodetips

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import kotlin.collections.joinToString

@Entity(
    tableName = "tip_segment_data_info_info",
    indices = [Index("tipId")]
)
data class TipSegmentDataInfoInfo (
    @PrimaryKey
    val id: Int,
    val tipId: Int,                     // Added for relation
    val startTime: Int,
    val endTime: Int,
    val recognition: Boolean,
    val position: Int,
    val subtitlesSource: String,
    val subtitlesAudio: String? = "",
    val wizardID: String? = "",
    val hiddenWords: String? = "",              // Changed due to room cannot save List<>
    val listenAndSpeak: String? = "",           // Changed due to room cannot save List<>
    val subtitlesTarget: String,
) {
    val listenAndSpeakList: List<String>
        get() = listenAndSpeak
            ?.split(",")
            ?.map(String::trim)
            ?.filter(String::isNotEmpty)
            .orEmpty()

    val hiddenWordsList: List<String>
        get() = hiddenWords
            ?.split(",")
            ?.map(String::trim)
            ?.filter(String::isNotEmpty)
            .orEmpty()

}