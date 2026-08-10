package com.lolaspeak.lolaspeak.database.entity.achievements


data class AchievementsProgressDataItem(
    val amount: Int,
    val id: Int,
    val image: String?,
    val level: Int,
    val progress: Int,
    val shareImage: String?,
    val type: String
)
