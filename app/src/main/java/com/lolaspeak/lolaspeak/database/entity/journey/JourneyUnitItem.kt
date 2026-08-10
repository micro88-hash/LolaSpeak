package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "journey_unit_item",
    primaryKeys = ["id", "itemId", "type"],
    indices = [
        Index(value = ["id", "itemId", "type"], unique = true)
    ]
)
data class JourneyUnitItem(
    val id: Int,
    val itemId: Int,
    val type: String,
    val state: String,
    val coverImage: String?,
    val coverVideo: String?,
    val largePreviewImage: String?,
    val largePreviewVideo: String?,
    val isLoscarMode: Boolean?,
    val courseId: Int?,
    val englishLevel: String?,
    val isGuidedSpeaking: Boolean?,
    val started: Boolean?,
    val useReadAndSpeakMode: Boolean?,
    val improveEpisodesPronunciation: Boolean?
)
