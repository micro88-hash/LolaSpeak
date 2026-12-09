package com.lolaspeak.lolaspeak.modules.leaderboarduser

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity
import com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenter
import com.lolaspeak.lolaspeak.modules.leaderboarduser.router.LeaderboardUserRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object LeaderboardUserConfigurator {

    fun configure(activity: LeaderboardUserActivity) {
        val router = LeaderboardUserRouter(WeakReference(activity))
        val presenter = LeaderboardUserPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = LeaderboardUserInteractor(
            presenter,
            LeaderboardNetworking(NetworkApi.INSTANCE.service),
            application.mixpanelAnalytics,
            InternalAnalyticsV2(WeakReference(activity)),
            getIsEditModeExtra(activity),
            getAvatarUrl(activity),
            getUsername(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getIsEditModeExtra(activity: LeaderboardUserActivity): Boolean {
        return activity.intent.getBooleanExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false)
    }

    private fun getAvatarUrl(activity: LeaderboardUserActivity): String {
        return activity.intent.getStringExtra(LeaderboardUserActivity.AVATAR_URL_EXTRA) ?: ""
    }

    private fun getUsername(activity: LeaderboardUserActivity): String {
        return activity.intent.getStringExtra(LeaderboardUserActivity.USERNAME_EXTRA) ?: ""
    }
}
