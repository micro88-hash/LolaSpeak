package com.lolaspeak.lolaspeak.database.entity.speak


data class SpeakResponse(
    val chats: List<SpeakReadingChat>,
    val courses: List<Course>,
    val freeSpeaking: FreeSpeakingData,
    val position: List<String>,
    val pronunciation: List<PhrasePack>
)
