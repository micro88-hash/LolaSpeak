package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection

data class JourneyNextSectionItem(
    val available: Boolean,
    val description: String,
    val id: Int,
    val image: String,
    val name: String,
    val position: Int,
    val showViewAllButton: Boolean,
    val totalLessons: Int
) {
    constructor(
        model: JourneyNextSection,
        allItemsCompleted: Boolean,
        showViewAllButton: Boolean
    ) : this(
        available = allItemsCompleted,
        description = model.description.orEmpty(),
        id = model.id,
        image = model.image.orEmpty(),
        name = model.name,
        position = model.position,
        showViewAllButton = showViewAllButton,
        totalLessons = model.numberOfItems
    )
}
