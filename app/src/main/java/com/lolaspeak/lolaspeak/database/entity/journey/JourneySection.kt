package com.lolaspeak.lolaspeak.database.entity.journey


data class JourneySection(
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    val units: List<JourneyUnit>
)
