package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor

import com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworkingInput
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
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
class EpisodeInfoInteractor : EpisodeInfoInteractorInput, CoroutineScope {
    private var k: ,
    private var episode: EpisodeInfoData
    private val episodeId: Int
    private val episodeInfoNetworking: EpisodeInfoNetworkingInput
    private var initializationJob: Job
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: EpisodeInfoPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private var source: Source
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun EpisodeInfoInteractor(presenter: EpisodeInfoPresenterInput, episodeInfoNetworking: EpisodeInfoNetworkingInput, profileNetworking: ProfileNetworkingInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, i: Int, source: Source): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        episodeInfoNetworking = episodeInfoNetworking
        profileNetworking = profileNetworking
        leaderboardMyXpService = leaderboardMyXpService
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        episodeId = i
        source = source
        user = User()
    }
    fun onResume(): Unit {
        initialize()
        checkXpChange()
        checkNewAchievements()
        checkUserFeedbackNeeded()
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, EpisodeInfoInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun requestCloseActivity(): Unit {
        presenter.closeActivity()
    }
    fun onPracticeRequested(): Unit {
        Source source
        val episodeInfoPresenterInput: EpisodeInfoPresenterInput = presenter
        val episodeInfoData: EpisodeInfoData = episode
        Intrinsics.checkNotNull(episodeInfoData)
        val id: Int = episodeInfoData.getId()
        if (source == Source.FEED_NEXT_EPISODE_BUTTON) {
        source = Source.FEED_NEXT_EPISODE_BUTTON
        } else {
        source = Source.EPISODE_INFO
        episodeInfoPresenterInput.presentPractice(id, source)
    }
    fun onOscarRequested(): Unit {
        val episodeInfoData: EpisodeInfoData = episode
        if (episodeInfoData != null) {
        presenter.presentOscar(episodeInfoData.getId())
    }
    fun onTipsRequested(): Unit {
        val episodeInfoData: EpisodeInfoData = episode
        if (episodeInfoData != null) {
        presenter.presentTips(episodeInfoData.getId())
    }
    fun onPronunciationRequested(): Unit {
        val episodeInfoData: EpisodeInfoData = episode
        if (episodeInfoData != null) {
        presenter.presentPronunciation(episodeInfoData.getId())
    }
    fun onRecordingRequested(): Unit {
        val episodeInfoData: EpisodeInfoData = episode
        if (episodeInfoData != null) {
        presenter.presentReview(episodeInfoData)
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, EpisodeInfoInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, EpisodeInfoInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun checkUserFeedbackNeeded(): Unit {
        if (episode != null) {
        val localStorageInput: LocalStorageInput = localStorage
        val id: String = user.getId()
        val episodeInfoData: EpisodeInfoData = episode
        Intrinsics.checkNotNull(episodeInfoData)
        if (localStorageInput.getCourseUserFeedbackShown(id, String.valueOf(episodeInfoData.getCourseId()))) {
        return
        launch(this, Dispatchers.getIO(), null, EpisodeInfoInteractor$checkUserFeedbackNeeded$1(this, null), 2, null)
    }
}
