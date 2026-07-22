package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramItem as NetworkFreeSpeakingProgramItem

data class FreeSpeakingProgramItem(
    val id: Int,
    val description: String,
    val image: String,
    val goalsCount: Int,
    val goalsPassed: Int,
    val completed: Boolean,
    val state: FreeSpeakingProgramItemState
) {
    constructor(
        model: NetworkFreeSpeakingProgramItem,
        state: FreeSpeakingProgramItemState
    ) : this(
        model.id,
        model.description ?: "",
        model.smallImage ?: "",
        model.goalsCount,
        model.progress?.goalsPassed ?: 0,
        model.progress?.completed ?: false,
        state
    )
}
