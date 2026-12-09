package com.lolaspeak.lolaspeak.modules.leaderboard.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LeaderboardInteractor(
    private val presenter: LeaderboardPresenterInput,
    private val networking: LeaderboardNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : LeaderboardInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    override fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val response = networking.getLeaderboard()
            if (response != null && response.assigned) {
                val data = response.data
                if (data != null) {
                    val endTimestamp = response.endTimestamp * 1000
                    val leagues = data.leagues.map { LeaderboardLeagueItem(it) }
                    val users = data.users.map { LeaderboardUserItem(it) }
                    withContext(Dispatchers.Main) {
                        presenter.presentLeaderboard(endTimestamp, leagues, users)
                        presenter.presentLoaderState(false)
                    }
                    return@launch
                }
            }
            presenter.close()
        }
    }

    override fun requestClose() {
        mixpanelAnalytics.LEADERBOARD_TABLE_CLOSE()
        presenter.close()
    }
}
