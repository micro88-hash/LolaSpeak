package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "journey_unit_item",
    primaryKeys = ["id", "itemId", "type"],
    indices = [
        Index(value = ["id", "item_id", "type"], unique = true)
    ]
)
data class JourneyUnitItem(
    val id: Int,
    @ColumnInfo("item_id")
    val itemId: Int,
    val type: String,
    @ColumnInfo("course_id")
    val courseId: Int?,
    @ColumnInfo("cover_image")
    val coverImage: String?,
    @ColumnInfo("cover_video")
    val coverVideo: String?,
    @ColumnInfo("english_level")
    val englishLevel: String?,
    @ColumnInfo("improve_episodes_pronunciation")
    val improveEpisodesPronunciation: Boolean?,
    @ColumnInfo("is_guided_speaking")
    val isGuidedSpeaking: Boolean?,
    @ColumnInfo("is_loscar_mode")
    val isLoscarMode: Boolean?,
    @ColumnInfo("large_preview_image")
    val largePreviewImage: String?,
    @ColumnInfo("large_preview_video")
    val largePreviewVideo: String?,
    val started: Boolean?,
    val state: String,
    @ColumnInfo("use_read_and_speak_mode")
    val useReadAndSpeakMode: Boolean?
)
