package com.lolaspeak.lolaspeak.modules.leaderboardresult.activity

import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData

interface LeaderboardResultActivityInput {
    fun close()
    fun displayMiddleOrDemotionResult(data: LeaderboardResultData)
    fun displayTopThreeResult(data: LeaderboardResultData)
    fun displayPromotionResult(data: LeaderboardResultData, currentLanguage: String)
}
