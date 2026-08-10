package com.lolaspeak.lolaspeak.database.entity.challenges


data class ChallengeDetailsItem(
    val cover: String?,
    val description: String?,
    val id: Int,
    val title: String,
    val position: Int,
    val progress: Float,
    val available: Boolean,
    val availableAt: Long?
)
