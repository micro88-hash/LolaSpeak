package com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter

import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import java.lang.ref.WeakReference

class LeaderboardResultPresenter(
    private val activity: WeakReference<LeaderboardResultActivityInput>
) : LeaderboardResultPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentMiddleOrDemotionResult(data: LeaderboardResultData) {
        activity.get()?.displayMiddleOrDemotionResult(data)
    }

    override fun presentTopThreeResult(data: LeaderboardResultData) {
        activity.get()?.displayTopThreeResult(data)
    }

    override fun presentPromotionResult(data: LeaderboardResultData, currentLanguage: String) {
        activity.get()?.displayPromotionResult(data, currentLanguage)
    }
}
