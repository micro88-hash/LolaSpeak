package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramSection as NetworkFreeSpeakingProgramSection

data class FreeSpeakingProgramSection(
    val id: Int,
    val name: String,
    val image: String,
    val completed: Boolean,
    val locked: Boolean,
    val available: Boolean,
    val expanded: Boolean,
    val items: List<FreeSpeakingProgramItem>
) {
    constructor(
        model: NetworkFreeSpeakingProgramSection,
        expanded: Boolean,
        items: List<FreeSpeakingProgramItem>
    ) : this(
        model.id,
        model.name,
        model.smallImage ?: "",
        model.completed,
        model.locked,
        model.available,
        expanded,
        items
    )
}
