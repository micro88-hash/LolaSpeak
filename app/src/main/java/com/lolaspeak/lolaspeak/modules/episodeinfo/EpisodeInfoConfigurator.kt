package com.lolaspeak.lolaspeak.modules.episodeinfo

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object EpisodeInfoConfigurator {
    private var xi: ,
    private var episodeInfoRouter: EpisodeInfoRouter
    private var episodeInfoPresenter: EpisodeInfoPresenter
    private var application: Application
    private var application2: Application
    fun getEpisodeId(activity: EpisodeInfoActivity): Int {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0)
    }
    fun getSource(activity: EpisodeInfoActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
