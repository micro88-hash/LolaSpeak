package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingByTopicsResponse(
    val freeSpeaking: FreeSpeakingData,
    val categories: List<FreeSpeakingCategory>
)
