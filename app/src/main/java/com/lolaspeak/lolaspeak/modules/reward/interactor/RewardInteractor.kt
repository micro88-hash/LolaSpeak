package com.lolaspeak.lolaspeak.modules.reward.interactor

import androidx.media3.common.MimeTypes
import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.reward.model.RewardScreenType
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
class RewardInteractor : RewardInteractorInput, CoroutineScope {
    private var k: ,
    private val courseTitle: String
    private val episodeId: Int
    private val episodeName: String
    private val episodesCount: Int
    private val finishedEpisodesCount: Int
    private val improveEpisodesPronunciation: Boolean
    private val intonation: Int
    private val isOscarMode: Boolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: RewardPresenterInput
    private val pronunciationScore: Int
    private val proxy: HttpProxyCacheServer
    private val quality: Int
    private var rewardScreenType: RewardScreenType
    private val smoothness: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun RewardInteractor(presenter: RewardPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, i: Int, i2: Int, i3: Int, i4: Int, i5: Int, i6: Int, z: Boolean, z2: Boolean, i7: Int, episodeName: String, courseTitle: String, proxy: HttpProxyCacheServer): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        quality = i
        pronunciationScore = i2
        smoothness = i3
        intonation = i4
        episodesCount = i5
        finishedEpisodesCount = i6
        isOscarMode = z
        improveEpisodesPronunciation = z2
        episodeId = i7
        episodeName = episodeName
        courseTitle = courseTitle
        proxy = proxy
        rewardScreenType = RewardScreenType.CORRECT_WORDS_SCORE
    }
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentTitle(quality, isOscarMode)
        if (isOscarMode) {
        presenter.presentDescription(quality, episodesCount, finishedEpisodesCount, x, y)
        } else {
        presenter.presentProgressCompletedAudio()
    }
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
    fun requestInitialData(): Unit {
        rewardScreenType = RewardScreenType.CORRECT_WORDS_SCORE
        val z: Boolean = isOscarMode
        if (z && quality >= 80 && episodesCount == finishedEpisodesCount + 1) {
        presenter.presentCongratulationVideo()
        return
        presenter.presentQuality(quality, z)
        if (isOscarMode) {
        presenter.presentOscarProgress(episodesCount, finishedEpisodesCount)
        } else {
        presenter.presentModuleAsPracticeReward()
    }
    fun requestPlayExampleAudio(audio: SmoothnessIntonationAudio): Unit {
        mixpanelAnalytics.PRONUNCIATION_SCORE_LISTEN_SAMPLE(audio.toString())
        requestStopExampleAudio()
        presenter.presentPlayExampleAudio(audio)
    }
    fun requestStopExampleAudio(): Unit {
        presenter.presentStopExampleAudio()
    }
    fun requestPronunciationScoreScreen(): Unit {
        requestStopExampleAudio()
        if (!improveEpisodesPronunciation) {
        requestToCloseActivity()
        return
        rewardScreenType = RewardScreenType.INITIAL_PRONUNCIATION_SCORE
        mixpanelAnalytics.PRONUNCIATION_SCORE_VIEW(courseTitle, episodeName, pronunciationScore)
        presenter.presentPronunciationScoreScreen()
        launch(this, null, null, RewardInteractor$requestPronunciationScoreScreen$1(this, null), 3, null)
    }
    fun requestUpdatedPronunciationScoreScreen(): Unit {
        rewardScreenType = RewardScreenType.UPDATED_PRONUNCIATION_SCORE
        presenter.presentUpdatedPronunciationScoreScreen()
    }
    fun requestNewPronunciationScore(newScore: Int): Unit {
        launch(this, null, null, RewardInteractor$requestNewPronunciationScore$1(this, newScore, null), 3, null)
    }
    fun openPronunciation(): Unit {
        presenter.stopProgressAudio()
        presenter.presentPronunciation(episodeId)
    }
    fun requestToCloseActivity(): Unit {
        if (rewardScreenType == RewardScreenType.INITIAL_PRONUNCIATION_SCORE) {
        mixpanelAnalytics.PRONUNCIATION_SCORE_CLOSE(episodeName)
        presenter.closeActivity()
    }
    fun requestToSkipPronunciation(): Unit {
        mixpanelAnalytics.PRONUNCIATION_SCORE_SKIP(episodeName)
        presenter.closeActivity()
    }
    fun requestToRepeat(): Unit {
        presenter.presentTryAgain()
    }
    fun requestSmoothnessIntonationScreen(): Unit {
        presenter.stopProgressAudio()
        if (isOscarMode) {
        requestToCloseActivity()
        return
        rewardScreenType = RewardScreenType.FLUENCY_INTONATION_SCORE
        mixpanelAnalytics.PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(courseTitle, episodeName, intonation, smoothness)
        presenter.presentSmoothnessIntonationScreen(smoothness, intonation)
    }
}
