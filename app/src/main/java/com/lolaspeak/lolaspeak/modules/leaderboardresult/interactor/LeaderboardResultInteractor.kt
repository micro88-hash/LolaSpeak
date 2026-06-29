package com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class LeaderboardResultInteractor : LeaderboardResultInteractorInput, CoroutineScope {
    private var xi: ,
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val leaderboardResultData: LeaderboardResultData
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: LeaderboardResultPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun LeaderboardResultInteractor(presenter: LeaderboardResultPresenterInput, leaderboardNetworking: LeaderboardNetworkingInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, leaderboardResultData: LeaderboardResultData): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        leaderboardNetworking = leaderboardNetworking
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        leaderboardResultData = leaderboardResultData
    }
    fun initialize(): Unit {
        if (leaderboardResultData != null) {
        launch(this, Dispatchers.getIO(), null, LeaderboardResultInteractor$initialize$1(this, null), 2, null)
        if (leaderboardResultData.getZone() == LeaderboardZone.MIDDLE || leaderboardResultData.getZone() == LeaderboardZone.DEMOTION) {
        presenter.presentMiddleOrDemotionResult(leaderboardResultData)
        return
        if (leaderboardResultData.getPosition() <= 3) {
        presenter.presentTopThreeResult(leaderboardResultData)
        return
        val leaderboardResultPresenterInput: LeaderboardResultPresenterInput = presenter
        val leaderboardResultData: LeaderboardResultData = leaderboardResultData
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        leaderboardResultPresenterInput.presentPromotionResult(leaderboardResultData, currentLanguage)
        return
        presenter.close()
    }
    fun requestClose(): Unit {
        mixpanelAnalytics.LEADERBOARD_FINISHED_WEEK_CLOSE()
        presenter.close()
    }
}
