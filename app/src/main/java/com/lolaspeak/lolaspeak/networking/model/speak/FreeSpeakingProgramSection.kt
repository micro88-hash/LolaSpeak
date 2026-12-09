package com.lolaspeak.lolaspeak.networking.model.speak


data class FreeSpeakingProgramSection(
    val id: Int,
    val name: String,
    val image: String?,
    val smallImage: String?,
    val completed: Boolean,
    val locked: Boolean,
    val available: Boolean,
    val items: List<FreeSpeakingProgramItem>,
)
