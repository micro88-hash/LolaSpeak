package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class SpeakResponse(
    val courses: List<Course>,
    @SerializedName("free_speaking")
    val freeSpeaking: FreeSpeakingData,
    val pronunciation: List<PhrasePack>,
    val chats: List<SpeakReadingChat>,
    val position: List<String>
)
