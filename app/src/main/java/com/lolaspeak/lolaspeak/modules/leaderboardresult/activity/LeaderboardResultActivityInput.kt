package com.lolaspeak.lolaspeak.modules.leaderboardresult.activity

import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
interface LeaderboardResultActivityInput {

    fun close(): Unit
    fun displayMiddleOrDemotionResult(data: LeaderboardResultData): Unit
    fun displayPromotionResult(data: LeaderboardResultData, currentLanguage: String): Unit
    fun displayTopThreeResult(data: LeaderboardResultData): Unit
}
