package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class LoscarAwardItem(
    @SerializedName("completed_episodes_count")
    val completedEpisodesCount: Int,
    @SerializedName("course_id")
    val courseId: Int,
    @SerializedName("episodes_count")
    val episodesCount: Int,
    @SerializedName("title_image")
    val titleImage: String
)
