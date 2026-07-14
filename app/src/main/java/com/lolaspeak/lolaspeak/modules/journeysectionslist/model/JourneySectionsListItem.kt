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
    val state: State = State.LOCKED,
) {
    enum class State {
        COMPLETED,
        CURRENT,
        LOCKED,
    }

    constructor(model: JourneySectionsItem) : this(
        id = model.id,
        name = "Section ${model.position}",
        image = model.image.orEmpty(),
        position = model.position,
        description = model.description.orEmpty(),
        totalLessons = model.progress.total,
        completedLessons = model.progress.total, //model.progress.completed,
        state = State.COMPLETED  //if (model.progress.isCompleted) State.COMPLETED else State.LOCKED,
    )
}
