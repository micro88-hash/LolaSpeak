package com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class FreeSpeakingCategoryInteractor : FreeSpeakingCategoryInteractorInput, CoroutineScope {
    private var k: ,
    private val categoryId: Int
    private val categoryImage: String
    private val categoryName: String
    private var completedTopicsCount: Int
    private var initializationJob: Job
    private val isMyTopics: Boolean
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val presenter: FreeSpeakingCategoryPresenterInput
    private var selectedFreeSpeakingTopicId: Int
    private val topicsNetworking: FreeSpeakingCategoryNetworkingInput
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FreeSpeakingCategoryInteractor(presenter: FreeSpeakingCategoryPresenterInput, topicsNetworking: FreeSpeakingCategoryNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, paywallService: PaywallServiceInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, i: Int, categoryName: String, categoryImage: String, z: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        topicsNetworking = topicsNetworking
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        paywallService = paywallService
        leaderboardMyXpService = leaderboardMyXpService
        categoryId = i
        categoryName = categoryName
        categoryImage = categoryImage
        isMyTopics = z
        user = User()
        completedTopicsCount = -1
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, FreeSpeakingCategoryInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun close(): Unit {
        presenter.close()
    }
    fun onResume(): Unit {
        mixpanelAnalytics.SPEAK_AI_CHATS_TOPIC_VIEW(categoryId)
        initialize()
        checkXpChange()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, FreeSpeakingCategoryInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun requestTopic(item: FreeSpeakingCategoryTopicItem): Unit {
        selectedFreeSpeakingTopicId = item.getId()
        if (item.getAvailable()) {
        presenter.presentTopic(item.getId(), localStorage.getSelectedChatDifficulty().toString(), isMyTopics)
        return
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
}
