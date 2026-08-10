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
    val courseId: Int?,
    val coverImage: String?,
    val coverVideo: String?,
    val englishLevel: String?,
    val improveEpisodesPronunciation: Boolean?,
    val isGuidedSpeaking: Boolean?,
    val isLoscarMode: Boolean?,
    val largePreviewImage: String?,
    val largePreviewVideo: String?,
    val started: Boolean?,
    val state: String,
    val useReadAndSpeakMode: Boolean?
)
