package com.lolaspeak.lolaspeak.networking.model.journey_v4


data class JourneySectionsItem(
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    val description: String?,
    val progress: JourneySectionsItemProgress
)
