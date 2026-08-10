package com.lolaspeak.lolaspeak.networking.model.recent

import com.google.gson.annotations.SerializedName

data class RecentItem(
    @SerializedName("kind_of_recent")
    val kindOfRecent: String,
    val cover: String,
    val title: String,
    @SerializedName("secondary_title")
    val secondaryTitle: String,
    @SerializedName("item_id")
    val itemId: Int,
    @SerializedName("date_time")
    val dateTime: String,
    val available: Boolean
)
