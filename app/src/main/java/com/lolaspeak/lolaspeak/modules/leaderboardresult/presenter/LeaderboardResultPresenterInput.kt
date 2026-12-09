package com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter

import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData

interface LeaderboardResultPresenterInput {
    fun close()
    fun presentMiddleOrDemotionResult(data: LeaderboardResultData)
    fun presentTopThreeResult(data: LeaderboardResultData)
    fun presentPromotionResult(data: LeaderboardResultData, currentLanguage: String)
}
