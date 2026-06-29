package com.lolaspeak.lolaspeak.modules.grammartheory.interactor

import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GrammarTheoryInteractor : GrammarTheoryInteractorInput, CoroutineScope {
    private var xi: ,
    private val exerciseSource: GrammarExerciseSource
    private val grammarProgramId: Int
    private val grammarTheoryId: Int
    private var grammarTheoryIssueId: Int
    private val isAiContent: Boolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: GrammarTheoryNetworkingInput
    private var nextPractice: GrammarNextPractice
    private val presenter: GrammarTheoryPresenterInput
    private val showNextButton: Boolean
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun GrammarTheoryInteractor(presenter: GrammarTheoryPresenterInput, networking: GrammarTheoryNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, i: Int, i2: Int, z: Boolean, exerciseSource: GrammarExerciseSource, z2: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        grammarTheoryId = i
        grammarProgramId = i2
        showNextButton = z
        exerciseSource = exerciseSource
        isAiContent = z2
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, GrammarTheoryInteractor$initialize$1(this, null), 2, null)
    }
    fun onPageLoaded(): Unit {
        presenter.presentLoaderState(false)
    }
    fun requestNextPractice(): Unit {
        val grammarNextPractice: GrammarNextPractice = nextPractice
        if (grammarNextPractice != null) {
        val grammarTheoryPresenterInput: GrammarTheoryPresenterInput = presenter
        Intrinsics.checkNotNull(grammarNextPractice)
        grammarTheoryPresenterInput.presentActivityResult(grammarNextPractice)
        presenter.close()
    }
    fun requestIssue(): Unit {
        presenter.presentIssueReportModal(grammarTheoryIssueId)
    }
    fun requestClose(): Unit {
        presenter.close()
    }
}
