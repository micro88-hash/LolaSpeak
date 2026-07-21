package com.lolaspeak.lolaspeak.database.entity.watchpacks

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.youtubevideo.YoutubeVideo

data class WatchPacksData(
    @ColumnInfo("has_recent_activity")
    val hasRecentActivity: Boolean,
    @ColumnInfo("inbox_status")
    val inboxStatus: String,
    @ColumnInfo("recommend_videos")
    val recommendedVideos: List<RecommendedWatchVideo>,
    @ColumnInfo("watch_packs")
    val watchPacks: List<WatchPackData>,
    @ColumnInfo("youtube_videos")
    val youtubeVideos: List<YoutubeVideo>,
    @ColumnInfo("youtube_videos_count")
    val youtubeVideosCount: Int
)
