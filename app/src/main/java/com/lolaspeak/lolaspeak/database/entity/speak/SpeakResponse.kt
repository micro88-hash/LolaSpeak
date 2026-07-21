package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class SpeakResponse(
    val chats: List<SpeakReadingChat>,
    val courses: List<Course>,
    @ColumnInfo("free_speaking")
    val freeSpeaking: FreeSpeakingData,
    val position: List<String>,
    val pronunciation: List<PhrasePack>
)
