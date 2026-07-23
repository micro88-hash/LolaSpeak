package com.lolaspeak.lolaspeak.modules.reward.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.reward.model.RewardScreenType
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class RewardInteractor(
    private val presenter: RewardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val quality: Int,
    private val pronunciationScore: Int,
    private val smoothness: Int,
    private val intonation: Int,
    private val episodesCount: Int,
    private val finishedEpisodesCount: Int,
    private val isOscarMode: Boolean,
    private val improveEpisodesPronunciation: Boolean,
    private val episodeId: Int,
    private val episodeName: String,
    private val courseTitle: String,
    private val proxy: HttpProxyCacheServer
) : RewardInteractorInput, CoroutineScope by MainScope() {

    private var rewardScreenType: RewardScreenType = RewardScreenType.CORRECT_WORDS_SCORE

    override fun notifyProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentTitle(quality, isOscarMode)
        if (isOscarMode) {
            presenter.presentDescription(quality, episodesCount, finishedEpisodesCount, x, y)
        } else {
            presenter.presentProgressCompletedAudio()
        }
    }

    override fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }

    override fun requestInitialData() {
        rewardScreenType = RewardScreenType.CORRECT_WORDS_SCORE
        if (isOscarMode && quality >= 80 && episodesCount == finishedEpisodesCount + 1) {
            presenter.presentCongratulationVideo()
            return
        }
        presenter.presentQuality(quality, isOscarMode)
        if (isOscarMode) {
            presenter.presentOscarProgress(episodesCount, finishedEpisodesCount)
        } else {
            presenter.presentModuleAsPracticeReward()
        }
    }

    override fun requestPlayExampleAudio(audio: SmoothnessIntonationAudio) {
        mixpanelAnalytics.PRONUNCIATION_SCORE_LISTEN_SAMPLE(audio.toString())
        requestStopExampleAudio()
        presenter.presentPlayExampleAudio(audio)
    }

    override fun requestStopExampleAudio() {
        presenter.presentStopExampleAudio()
    }

    override fun requestPronunciationScoreScreen() {
        requestStopExampleAudio()
        if (!improveEpisodesPronunciation) {
            requestToCloseActivity()
            return
        }
        rewardScreenType = RewardScreenType.INITIAL_PRONUNCIATION_SCORE
        mixpanelAnalytics.PRONUNCIATION_SCORE_VIEW(courseTitle, episodeName, pronunciationScore)
        presenter.presentPronunciationScoreScreen()
        launch {
            delay(500)
            presenter.presentPronunciationScore(pronunciationScore)
        }
    }

    override fun requestUpdatedPronunciationScoreScreen() {
        rewardScreenType = RewardScreenType.UPDATED_PRONUNCIATION_SCORE
        presenter.presentUpdatedPronunciationScoreScreen()
    }

    override fun requestNewPronunciationScore(newScore: Int) {
        launch {
            delay(500)
            presenter.presentNewPronunciationScore(newScore)
        }
    }

    override fun openPronunciation() {
        presenter.stopProgressAudio()
        presenter.presentPronunciation(episodeId)
    }

    override fun requestToCloseActivity() {
        if (rewardScreenType == RewardScreenType.INITIAL_PRONUNCIATION_SCORE) {
            mixpanelAnalytics.PRONUNCIATION_SCORE_CLOSE(episodeName)
        }
        presenter.closeActivity()
    }

    override fun requestToSkipPronunciation() {
        mixpanelAnalytics.PRONUNCIATION_SCORE_SKIP(episodeName)
        presenter.closeActivity()
    }

    override fun requestToRepeat() {
        presenter.presentTryAgain()
    }

    override fun requestSmoothnessIntonationScreen() {
        presenter.stopProgressAudio()
        if (isOscarMode) {
            requestToCloseActivity()
            return
        }
        rewardScreenType = RewardScreenType.FLUENCY_INTONATION_SCORE
        mixpanelAnalytics.PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(
            courseTitle,
            episodeName,
            intonation,
            smoothness
        )
        presenter.presentSmoothnessIntonationScreen(smoothness, intonation)
    }
}
