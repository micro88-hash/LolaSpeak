package com.lolaspeak.lolaspeak.database.entity.leaderboard

import androidx.room.ColumnInfo

data class LeaderboardAvatarRequest(
    @ColumnInfo("avatar_url")
    val avatarUrl: String
)
