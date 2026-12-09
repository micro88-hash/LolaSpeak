package com.lolaspeak.lolaspeak.database.entity.streak


data class StreakData(
    val date: String,
    val state: String,
    val isFreeze: Boolean = false,
)
