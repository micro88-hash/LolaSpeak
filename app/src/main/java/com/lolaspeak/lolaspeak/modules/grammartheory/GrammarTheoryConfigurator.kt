package com.lolaspeak.lolaspeak.modules.grammartheory

import android.app.Application
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractor
import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenter
import com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import java.io.Serializable
import java.lang.ref.WeakReference
object GrammarTheoryConfigurator {
    private var xi: ,
    private var grammarTheoryRouter: GrammarTheoryRouter
    private var grammarTheoryPresenter: GrammarTheoryPresenter
    private var application: Application
    fun getGrammarTheoryId(activity: GrammarTheoryActivity): Int {
        return activity.getIntent().getIntExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, 0)
    }
    fun getGrammarProgramId(activity: GrammarTheoryActivity): Int {
        return activity.getIntent().getIntExtra("GRAMMAR_PROGRAM_ID_EXTRA", 0)
    }
    fun getShowNextButton(activity: GrammarTheoryActivity): Boolean {
        return activity.getIntent().getBooleanExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false)
    }
    fun getIsAiContent(activity: GrammarTheoryActivity): Boolean {
        return activity.getIntent().getBooleanExtra("IS_AI_CONTENT_EXTRA", false)
    }
    fun getExerciseSource(activity: GrammarTheoryActivity): GrammarExerciseSource {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource")
        return (GrammarExerciseSource) serializableExtra
    }
}
