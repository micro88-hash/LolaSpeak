package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

data class WatchPacksData(
    @SerializedName("inbox_status")
    val inboxStatus: String,
    @SerializedName("has_recent_activity")
    val hasRecentActivity: Boolean,
    @SerializedName("watch_packs")
    val watchPacks: List<WatchPackData>,
    @SerializedName("recommend_videos")
    val recommendedVideos: List<RecommendedWatchVideo>,
    @SerializedName("youtube_videos")
    val youtubeVideos: List<YoutubeVideo>,
    @SerializedName("youtube_videos_count")
    val youtubeVideosCount: Int
)
