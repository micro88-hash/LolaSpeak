package com.lolaspeak.lolaspeak.modules.grammartheory.interactor

import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GrammarTheoryInteractor(
    private val presenter: GrammarTheoryPresenterInput,
    private val networking: GrammarTheoryNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val grammarTheoryId: Int,
    private val grammarProgramId: Int,
    private val showNextButton: Boolean,
    private val exerciseSource: GrammarExerciseSource,
    private val isAiContent: Boolean
) : GrammarTheoryInteractorInput, CoroutineScope by MainScope() {

    private var nextPractice: GrammarNextPractice? = null
    private var grammarTheoryIssueId: Int = 0

    override fun initialize() {
        launch(Dispatchers.IO) {
            mixpanelAnalytics.GRAMMAR_VIEW_THEORY(exerciseSource)
            val response = if (isAiContent) {
                networking.getGrammarTheoryByAiContentId(grammarTheoryId)
            } else {
                networking.postGrammarHistory(
                    GrammarHistoryRequest(
                        grammarProgramId,
                        grammarTheoryId,
                        GrammarExerciseType.THEORY
                    )
                )
                val grammarTheoryResponse = if (grammarProgramId == 0) {
                    networking.getGrammarTheoryById(grammarTheoryId)
                } else {
                    networking.getGrammarTheoryByIdAndProgramId(grammarTheoryId, grammarProgramId)
                }
                if (grammarTheoryResponse != null) {
                    networking.postGrammarTheoryProgress(grammarTheoryId)
                }
                grammarTheoryResponse
            }
            if (response != null) {
                grammarTheoryIssueId = response.id
                nextPractice = response.nextPractice
                withContext(Dispatchers.Main) {
                    presenter.presentNextButtonState(showNextButton)
                    presenter.presentGrammarTheory(response.data)
                }
            } else {
                presenter.close()
            }
        }
    }

    override fun onPageLoaded() {
        presenter.presentLoaderState(false)
    }

    override fun requestNextPractice() {
        val nextPractice = nextPractice
        if (nextPractice != null) {
            presenter.presentActivityResult(nextPractice)
        }
        presenter.close()
    }

    override fun requestIssue() {
        presenter.presentIssueReportModal(grammarTheoryIssueId)
    }

    override fun requestClose() {
        presenter.close()
    }
}
