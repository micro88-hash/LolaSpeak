package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class PhrasePack(
    val id: Int,
    val title: String,
    val description: String?,
    val cover: String?,
    val categories: List<Int>,
    val level: String,
    @SerializedName("phrases_count")
    val phrasesCount: Int,
    @SerializedName("completed_phrases_count")
    val completedPhrasesCount: Int,
    val available: Boolean,
    val completed: Boolean
)
