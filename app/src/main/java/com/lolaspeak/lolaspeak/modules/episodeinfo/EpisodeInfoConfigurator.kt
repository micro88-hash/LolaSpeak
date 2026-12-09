package com.lolaspeak.lolaspeak.modules.episodeinfo

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor
import com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenter
import com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import java.lang.ref.WeakReference

object EpisodeInfoConfigurator {

    fun configure(activity: EpisodeInfoActivity) {
        val router = EpisodeInfoRouter(WeakReference(activity))
        val presenter = EpisodeInfoPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = EpisodeInfoInteractor(
            presenter,
            EpisodeInfoNetworking(NetworkApi.INSTANCE.service),
            ProfileNetworking(NetworkApi.INSTANCE.service),
            LeaderboardMyXpService(
                WeakReference(activity),
                LeaderboardNetworking(NetworkApi.INSTANCE.service),
            ),
            application.mixpanelAnalytics,
            application.localStorage,
            getEpisodeId(activity),
            getSource(activity),
        )
        activity.configure(interactor, router)
    }

    private fun getEpisodeId(activity: EpisodeInfoActivity): Int {
        return activity.intent.getIntExtra(EpisodeInfoActivity.EPISODE_ID_EXTRA, 0)
    }

    private fun getSource(activity: EpisodeInfoActivity): Source {
        return activity.intent.getSerializableExtra(EpisodeInfoActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }
}
