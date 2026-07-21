package com.lolaspeak.lolaspeak.database.entity.journey


data class JourneyUnit(
    val id: Int,
    val name: String?,
    val completed: Boolean,
    val items: List<JourneyUnitItem>
)
