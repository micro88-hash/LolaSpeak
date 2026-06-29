package com.lolaspeak.lolaspeak.modules.leaderboard.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder
data class LeaderboardUserItem(
    val avatar: String,
    val id: Int,
    val isZoneItem: Boolean,
    val me: Boolean,
    val name: String,
    val position: Int,
    val xp: Int,
    val zone: LeaderboardZone
)
