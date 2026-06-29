package com.lolaspeak.lolaspeak.modules.wordsreward.interactor

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordsreward.presenter.WordsRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.List
import kotlin.coroutines.CoroutineContext
import kotlin.math.MathKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class WordsRewardInteractor : WordsRewardInteractorInput, CoroutineScope {
    private var xi: ,
    private val correctAmount: Int
    private val exercisesAmount: Int
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: WordsRewardNetworkingInput
    private val presenter: WordsRewardPresenterInput
    private val words: List<Integer>
    private val wordsInProgressBeforePractice: Int
    private val wordsLearnedBeforePractice: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WordsRewardInteractor(presenter: WordsRewardPresenterInput, networking: WordsRewardNetworkingInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, words: List<Integer>, i: Int, i2: Int, i3: Int, i4: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        words = words
        correctAmount = i
        exercisesAmount = i2
        wordsLearnedBeforePractice = i3
        wordsInProgressBeforePractice = i4
    }
    fun initialize(): Unit {
        presenter.presentShowTranslations(!Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE))
        presenter.presentScore(MathKt.roundToInt((correctAmount / exercisesAmount) * 100))
        launch(this, Dispatchers.getIO(), null, WordsRewardInteractor$initialize$1(this, null), 2, null)
    }
    fun requestToClose(): Unit {
        presenter.close()
    }
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
}
