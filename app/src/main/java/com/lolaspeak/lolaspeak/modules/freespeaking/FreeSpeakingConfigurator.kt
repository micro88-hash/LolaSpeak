package com.lolaspeak.lolaspeak.modules.freespeaking

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity
import com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor
import com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenter
import com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object FreeSpeakingConfigurator {
    fun configure(activity: FreeSpeakingActivity) {
        val freeSpeakingRouter = FreeSpeakingRouter(WeakReference(activity))
        val freeSpeakingPresenter = FreeSpeakingPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FreeSpeakingInteractor(
                freeSpeakingPresenter,
                FreeSpeakingNetworking(NetworkApi.INSTANCE.service),
                FreeSpeakingCategoryNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                LeaderboardMyXpService(
                    WeakReference(activity),
                    LeaderboardNetworking(NetworkApi.INSTANCE.service)
                ),
                application.mixpanelAnalytics,
                application.localStorage
            ),
            freeSpeakingRouter
        )
    }
}
