package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class FreeSpeakingTopicItem(
    val id: Int,
    val image: String?,
    @SerializedName("small_image")
    val smallImage: String?,
    @SerializedName("smallest_image")
    val smallestImage: String?,
    val description: String?,
    @SerializedName("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    @SerializedName("goals_count")
    val goalsCount: Int,
    val progress: FreeSpeakingItemProgress?
//    @SerializedName("show_first")
//    val showFirst: Boolean,  // not used
)
