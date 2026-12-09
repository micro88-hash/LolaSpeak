package com.lolaspeak.lolaspeak.modules.grammartheory

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractor
import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenter
import com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import java.lang.ref.WeakReference

object GrammarTheoryConfigurator {
    fun configure(activity: GrammarTheoryActivity) {
        val grammarTheoryRouter = GrammarTheoryRouter(WeakReference(activity))
        val grammarTheoryPresenter = GrammarTheoryPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GrammarTheoryInteractor(
                grammarTheoryPresenter,
                GrammarTheoryNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                getGrammarTheoryId(activity),
                getGrammarProgramId(activity),
                getShowNextButton(activity),
                getExerciseSource(activity),
                getIsAiContent(activity)
            ),
            grammarTheoryRouter
        )
    }

    private fun getGrammarTheoryId(activity: GrammarTheoryActivity): Int {
        return activity.intent.getIntExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, 0)
    }

    private fun getGrammarProgramId(activity: GrammarTheoryActivity): Int {
        return activity.intent.getIntExtra(GrammarTheoryActivity.GRAMMAR_PROGRAM_ID_EXTRA, 0)
    }

    private fun getShowNextButton(activity: GrammarTheoryActivity): Boolean {
        return activity.intent.getBooleanExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false)
    }

    private fun getIsAiContent(activity: GrammarTheoryActivity): Boolean {
        return activity.intent.getBooleanExtra(GrammarTheoryActivity.IS_AI_CONTENT_EXTRA, false)
    }

    private fun getExerciseSource(activity: GrammarTheoryActivity): GrammarExerciseSource {
        return activity.intent.getSerializableExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA)
            as GrammarExerciseSource
    }
}
