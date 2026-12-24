package com.lolaspeak.lolaspeak.database.entity.achievements

import androidx.room.Entity

/**
 * One level of an achievement (e.g. LORD_OF_TIME level 2 = 60 minutes).
 * Seeded by BackendDatabase.MIGRATION_6_7; add rows here to define more levels.
 */
@Entity(tableName = "achievement_level_info", primaryKeys = ["type", "level"])
data class AchievementLevelInfo(
    val type: String,
    val level: Int,
    val amount: Int,
    val image: String?,
    val shareImage: String?,
)
