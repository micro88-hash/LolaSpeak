package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class FreeSpeakingByTopicsResponse(
    @ColumnInfo("free_speaking")
    val freeSpeaking: FreeSpeakingData,
    val categories: List<FreeSpeakingCategory>
)
