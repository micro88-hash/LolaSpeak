package com.lolaspeak.lolaspeak.networking.model.progress

import com.google.gson.annotations.SerializedName

data class LoscarAwardItem(
    @SerializedName("title_image")
    val titleImage: String?,
    @SerializedName("episodes_count")
    val episodesCount: Int,
    @SerializedName("completed_episodes_count")
    val completedEpisodesCount: Int,
    @SerializedName("course_id")
    val courseId: Int
)
