package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.Mechanism
import java.util.List
data class WatchPackData(
    @SerializedName("completed_count")
    val completedCount: Int,
    @SerializedName("cover_shape")
    val coverShape: String,
    val id: Int,
    @SerializedName("is_whole_collection")
    val isWholeCollection: Boolean,
    val items: List<WatchVideoPreview>,
    val meta: String,
    val title: String,
    @SerializedName("total_count")
    val totalCount: Int
)
