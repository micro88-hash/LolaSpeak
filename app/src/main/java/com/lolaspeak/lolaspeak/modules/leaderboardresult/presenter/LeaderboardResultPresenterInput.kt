package com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter

import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
interface LeaderboardResultPresenterInput {

    fun close(): Unit
    fun presentMiddleOrDemotionResult(data: LeaderboardResultData): Unit
    fun presentPromotionResult(data: LeaderboardResultData, currentLanguage: String): Unit
    fun presentTopThreeResult(data: LeaderboardResultData): Unit
}
