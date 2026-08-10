package com.lolaspeak.lolaspeak.database.entity.achievements


data class AchievementsProgressDataItem(
    val id: Int,
    val amount: Int,
    val image: String?,
    val shareImage: String?,
    val level: Int,
    val progress: Int,
    val type: String
)
