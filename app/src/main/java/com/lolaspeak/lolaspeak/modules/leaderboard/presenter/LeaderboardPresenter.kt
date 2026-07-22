package com.lolaspeak.lolaspeak.modules.leaderboard.presenter

import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivityInput
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import java.lang.ref.WeakReference

class LeaderboardPresenter(
    private val activity: WeakReference<LeaderboardActivityInput>
) : LeaderboardPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentLeaderboard(
        endTimestamp: Long,
        leagues: List<LeaderboardLeagueItem>,
        users: List<LeaderboardUserItem>
    ) {
        activity.get()?.displayLeaderboard(endTimestamp, leagues, users)
    }
}
