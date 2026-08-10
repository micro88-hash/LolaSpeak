package com.lolaspeak.lolaspeak.database.entity.watchpacks

import com.lolaspeak.lolaspeak.database.entity.youtubevideo.YoutubeVideo

data class WatchPacksData(
    val hasRecentActivity: Boolean,
    val inboxStatus: String,
    val recommendedVideos: List<RecommendedWatchVideo>,
    val watchPacks: List<WatchPackData>,
    val youtubeVideos: List<YoutubeVideo>,
    val youtubeVideosCount: Int
)
