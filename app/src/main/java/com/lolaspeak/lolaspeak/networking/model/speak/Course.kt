package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class Course(
    val id: Int,
    @SerializedName("title_image")
    val titleImage: String?,
    @SerializedName("cover_image")
    val coverImage: String?,
    @SerializedName("episodes_count")
    val episodesCount: Int,
    @SerializedName("completed_episodes_count")
    val completedEpisodesCount: Int,
    @SerializedName("available_for_free")
    val availableForFree: Boolean,
    @SerializedName("has_loscar")
    val hasLoscar: Boolean,
    val available: Boolean,
    val completed: Boolean
)
