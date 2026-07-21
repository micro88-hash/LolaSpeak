package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingProgramSection(
    val available: Boolean,
    val completed: Boolean,
    val id: Int,
    val image: String?,
    val items: List<FreeSpeakingProgramItem>,
    val locked: Boolean,
    val name: String,
    val smallImage: String?
)
