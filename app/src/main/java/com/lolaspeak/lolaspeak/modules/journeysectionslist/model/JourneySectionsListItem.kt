package com.lolaspeak.lolaspeak.modules.journeysectionslist.model

import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem

data class JourneySectionsListItem(
    val id: Int,
    val name: String,
    val image: String,
    val position: Int,
    val description: String,
    val totalLessons: Int,
    val completedLessons: Int,
    var state: State = State.LOCKED
) {
    constructor(model: JourneySectionsItem) : this(
        model.id,
        "Section ${model.position}",
        model.image ?: "",
        model.position,
        model.description ?: "",
        model.progress.total,
        model.progress.completed
    ) {
        // a section is passed once all its items are; the first section not passed is the current one and
        // the following sections stay locked (JourneySectionsListInteractor)
        if (model.progress.isCompleted) {
            state = State.COMPLETED
        }
    }

    enum class State {
        COMPLETED,
        CURRENT,
        LOCKED
    }
}
