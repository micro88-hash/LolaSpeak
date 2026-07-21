package com.lolaspeak.lolaspeak.database.entity.streak


data class StreaksReachedGoal(
    val count: Int,
    val goal: Int,
    val id: Int?,
    val type: String
)
