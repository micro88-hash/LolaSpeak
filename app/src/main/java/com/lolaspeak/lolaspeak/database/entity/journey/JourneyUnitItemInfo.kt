package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Entity
import androidx.room.Index
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnitItem

@Entity(
    tableName = "journey_unit_item_info",
    indices = [Index("unitId")],
    primaryKeys = ["itemId", "type"],
)
data class JourneyUnitItemInfo(
    // NOTE: `id` is the content id (episode / phrase pack / ...) and repeats across sections,
    // so the journey item id is the primary key. Using `id` as PK silently dropped items (schema v5).
    // The API returns an EPISODES and a TIPS item with the same item_id (opening the tips saves the
    // item with include_tips), so since v12 the key is (itemId, type).
    val id: Int,
    val itemId: Int,
    val unitId: Int,
    /** Order of the item inside its unit, as returned by the API (0 for data seeded before v6). */
    val position: Int = 0,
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
