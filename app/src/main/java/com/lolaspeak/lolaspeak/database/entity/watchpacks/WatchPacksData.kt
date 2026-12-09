package com.lolaspeak.lolaspeak.database.entity.watchpacks

import com.lolaspeak.lolaspeak.database.entity.youtubevideo.YoutubeVideo

data class WatchPacksData(
    val inboxStatus: String,
    val hasRecentActivity: Boolean,
    val watchPacks: List<WatchPackData>,
    val recommendedVideos: List<RecommendedWatchVideo>,
    val youtubeVideos: List<YoutubeVideo>,
    val youtubeVideosCount: Int
)
