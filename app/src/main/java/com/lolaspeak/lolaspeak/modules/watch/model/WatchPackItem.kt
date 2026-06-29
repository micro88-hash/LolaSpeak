package com.lolaspeak.lolaspeak.modules.watch.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.util.List
import kotlin.collections.CollectionsKt
data class WatchPackItem(
    val completedCount: Int,
    val coverShape: WatchPackItemCoverShape,
    val id: Int,
    val isWholeCollection: Boolean,
    val name: String,
    val totalCount: Int,
    val type: WatchPackItemType,
    val videos: List<WatchPackItemVideo>,
    val youtubeVideo: YoutubeVideo
)
