package com.lolaspeak.lolaspeak.database.entity.streak


data class StreaksReachedGoal(
    val goal: Int,
    val type: String,
    val count: Int,
    val id: Int?
)
