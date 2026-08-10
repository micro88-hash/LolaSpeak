package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.google.gson.annotations.SerializedName

data class WatchPackData(
    val id: Int,
    val title: String,
    @SerializedName("cover_shape")
    val coverShape: String,
    @SerializedName("is_whole_collection")
    val isWholeCollection: Boolean,
    val items: List<WatchVideoPreview>,
    @SerializedName("completed_count")
    val completedCount: Int,
    @SerializedName("total_count")
    val totalCount: Int,
    val meta: String?
)
