package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnitItem

@Entity(
    tableName = "journey_unit_item_info",
    indices = [Index("unitId")]
)
data class JourneyUnitItemInfo(
    @PrimaryKey
    val id: Int,
    val itemId: Int,
    val unitId: Int,
    val type: String,
    val state: String,
    val coverImage: String? = "",
    val coverVideo: String? = "",
    val largePreviewImage: String? = "",
    val largePreviewVideo: String? = "",
    val isLoscarMode: Boolean? = false,
    val courseId: Int? = -1,
    val englishLevel: String? = "",
    val isGuidedSpeaking: Boolean? = false,
    val started: Boolean? = false,
    val useReadAndSpeakMode: Boolean? = false,
    val improveEpisodesPronunciation: Boolean? = false
)

fun JourneyUnitItemInfo.toJourneyUnitItemInfoModel() = JourneyUnitItem(
    id = id,
    itemId = itemId,
    type = type,
    state = state,
    coverImage = coverImage,
    coverVideo = coverVideo,
    largePreviewImage = largePreviewImage,
    largePreviewVideo = largePreviewVideo,
    isLoscarMode = isLoscarMode,
    courseId = courseId,
    englishLevel = englishLevel,
    isGuidedSpeaking = isGuidedSpeaking,
    started = started,
    useReadAndSpeakMode = useReadAndSpeakMode,
    improveEpisodesPronunciation = improveEpisodesPronunciation,
)
