package com.lolaspeak.lolaspeak.services.leaderboard

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface LeaderboardMyXpServiceInput {

    suspend fun checkXpChange(): Any
    fun setMyXpData(leaderboardMyXpData: LeaderboardMyXpData): Unit
}
