package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.util.List
data class WatchPacksData(
    @SerializedName("has_recent_activity")
    val hasRecentActivity: Boolean,
    @SerializedName("inbox_status")
    val inboxStatus: String,
    @SerializedName("recommend_videos")
    val recommendedVideos: List<RecommendedWatchVideo>,
    @SerializedName("watch_packs")
    val watchPacks: List<WatchPackData>,
    @SerializedName("youtube_videos")
    val youtubeVideos: List<YoutubeVideo>,
    @SerializedName("youtube_videos_count")
    val youtubeVideosCount: Int
)
