package com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class LeaderboardResultInteractor(
    private val presenter: LeaderboardResultPresenterInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val leaderboardResultData: LeaderboardResultData?
) : LeaderboardResultInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        if (leaderboardResultData != null) {
            launch(Dispatchers.IO) {
                mixpanelAnalytics.LEADERBOARD_FINISHED_WEEK_VIEW()
                leaderboardNetworking.notifyLeaderboardResultSeen()
            }
            if (leaderboardResultData.zone == LeaderboardZone.MIDDLE ||
                leaderboardResultData.zone == LeaderboardZone.DEMOTION
            ) {
                presenter.presentMiddleOrDemotionResult(leaderboardResultData)
            } else if (leaderboardResultData.position <= 3) {
                presenter.presentTopThreeResult(leaderboardResultData)
            } else {
                presenter.presentPromotionResult(
                    leaderboardResultData,
                    localStorage.currentLanguage
                )
            }
        } else {
            presenter.close()
        }
    }

    override fun requestClose() {
        mixpanelAnalytics.LEADERBOARD_FINISHED_WEEK_CLOSE()
        presenter.close()
    }
}
