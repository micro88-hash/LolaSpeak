package com.lolaspeak.lolaspeak.database.entity.challenges


data class ChallengeDetailsItem(
    val available: Boolean,
    val availableAt: Long?,
    val cover: String?,
    val description: String?,
    val id: Int,
    val position: Int,
    val progress: Float,
    val title: String
)
