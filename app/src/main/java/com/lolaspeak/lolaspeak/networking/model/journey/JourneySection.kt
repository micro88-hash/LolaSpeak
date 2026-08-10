package com.lolaspeak.lolaspeak.networking.model.journey


data class JourneySection(
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    val units: List<JourneyUnit>
)
