package com.lolaspeak.lolaspeak.modules.profile.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import io.sentry.protocol.Response
import io.sentry.protocol.User
data class LeaderboardButtonsData(
    val assigned: Boolean,
    val avatar: String,
    val leagueBackground: String,
    val leagueImage: String,
    val leagueName: String,
    val position: Int,
    val username: String,
    val xp: Int,
    val zone: LeaderboardZone
)
