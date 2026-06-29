package com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter

import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import java.lang.ref.WeakReference
class LeaderboardResultPresenter : LeaderboardResultPresenterInput {
    private var xi: ,
    fun LeaderboardResultPresenter(activity: WeakReference<LeaderboardResultActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val leaderboardResultActivityInput: LeaderboardResultActivityInput = activity.get()
        if (leaderboardResultActivityInput != null) {
        leaderboardResultActivityInput.close()
    }
    fun presentMiddleOrDemotionResult(data: LeaderboardResultData): Unit {
        val leaderboardResultActivityInput: LeaderboardResultActivityInput = activity.get()
        if (leaderboardResultActivityInput != null) {
        leaderboardResultActivityInput.displayMiddleOrDemotionResult(data)
    }
    fun presentTopThreeResult(data: LeaderboardResultData): Unit {
        val leaderboardResultActivityInput: LeaderboardResultActivityInput = activity.get()
        if (leaderboardResultActivityInput != null) {
        leaderboardResultActivityInput.displayTopThreeResult(data)
    }
    fun presentPromotionResult(data: LeaderboardResultData, currentLanguage: String): Unit {
        val leaderboardResultActivityInput: LeaderboardResultActivityInput = activity.get()
        if (leaderboardResultActivityInput != null) {
        leaderboardResultActivityInput.displayPromotionResult(data, currentLanguage)
    }
}
