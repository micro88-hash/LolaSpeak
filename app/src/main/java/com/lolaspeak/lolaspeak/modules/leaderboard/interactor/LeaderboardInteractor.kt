package com.lolaspeak.lolaspeak.modules.leaderboard.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class LeaderboardInteractor : LeaderboardInteractorInput, CoroutineScope {
    private var xi: ,
    private var initializationJob: Job
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: LeaderboardNetworkingInput
    private val presenter: LeaderboardPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun LeaderboardInteractor(presenter: LeaderboardPresenterInput, networking: LeaderboardNetworkingInput, remoteConfigService: RemoteConfigServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        remoteConfigService = remoteConfigService
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, LeaderboardInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun requestClose(): Unit {
        mixpanelAnalytics.LEADERBOARD_TABLE_CLOSE()
        presenter.close()
    }
}
