package com.lolaspeak.lolaspeak.database.entity.challenges


data class ChallengeListItem(
    val available: Boolean,
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val position: Int,
    val started: Boolean
)
