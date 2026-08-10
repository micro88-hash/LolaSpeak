package com.lolaspeak.lolaspeak.database.entity.speak


data class SpeakResponse(
    val courses: List<Course>,
    val freeSpeaking: FreeSpeakingData,
    val pronunciation: List<PhrasePack>,
    val chats: List<SpeakReadingChat>,
    val position: List<String>
)
