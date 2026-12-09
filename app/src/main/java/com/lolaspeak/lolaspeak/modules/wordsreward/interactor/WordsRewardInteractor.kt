package com.lolaspeak.lolaspeak.modules.wordsreward.interactor

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordsreward.presenter.WordsRewardPresenterInput
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsRewardInteractor(
    private val presenter: WordsRewardPresenterInput,
    private val networking: WordsRewardNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val words: List<Int>,
    private val correctAmount: Int,
    private val exercisesAmount: Int,
    private val wordsLearnedBeforePractice: Int,
    private val wordsInProgressBeforePractice: Int
) : WordsRewardInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        presenter.presentShowTranslations(localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE)
        val score = ((correctAmount.toFloat() / exercisesAmount.toFloat()) * 100f).roundToInt()
        presenter.presentScore(score)
        launch(Dispatchers.IO) {
            val statisticsData = networking.retrieveWordsPracticeStatistics(
                WordsPracticeStatisticsRequest(words)
            )
            if (statisticsData != null) {
                val newLearned = statisticsData.wordsLearnedTotal - wordsLearnedBeforePractice
                val newInProgress = statisticsData.wordsInProgressTotal - wordsInProgressBeforePractice
                withContext(Dispatchers.Main) {
                    presenter.presentActivityResult(statisticsData.completed.map { it.id })
                    presenter.presentCompletedWords(newLearned, statisticsData.completed)
                    presenter.presentInProgressWords(newInProgress, statisticsData.inProgress)
                }
            }
        }
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun notifyProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
}
