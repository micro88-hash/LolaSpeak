package com.lolaspeak.lolaspeak.database.entity.journey


data class JourneySection(
    val id: Int,
    val image: String?,
    val name: String,
    val position: Int,
    val units: List<JourneyUnit>
)
