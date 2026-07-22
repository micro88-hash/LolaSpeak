package com.lolaspeak.lolaspeak.modules.grammardetails

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity
import com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor
import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenter
import com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouter
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsService
import java.lang.ref.WeakReference

object GrammarDetailsConfigurator {

    fun configure(activity: GrammarDetailsActivity) {
        val grammarDetailsRouter = GrammarDetailsRouter(WeakReference(activity))
        val grammarDetailsPresenter = GrammarDetailsPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GrammarDetailsInteractor(
                grammarDetailsPresenter,
                application.mixpanelAnalytics,
                GrammarDetailsService(),
                application.localStorage,
                getOriginalText(activity),
                getOriginalTextEnglish(activity),
                getRecognizedText(activity),
                getTargetText(activity),
                getMistakeIndices(activity),
                getImprovedIndices(activity),
                getIncorrectMeaning(activity),
                getGrammarTask(activity),
                getAssignmentText(activity),
                getSource(activity)
            ),
            grammarDetailsRouter
        )
    }

    private fun getOriginalText(activity: GrammarDetailsActivity): String {
        return activity.intent.getStringExtra(GrammarDetailsActivity.ORIGINAL_TEXT_EXTRA) ?: ""
    }

    private fun getOriginalTextEnglish(activity: GrammarDetailsActivity): String {
        return activity.intent.getStringExtra(GrammarDetailsActivity.ORIGINAL_TEXT_ENGLISH_EXTRA) ?: ""
    }

    private fun getRecognizedText(activity: GrammarDetailsActivity): String {
        return activity.intent.getStringExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA) ?: ""
    }

    private fun getTargetText(activity: GrammarDetailsActivity): String {
        return activity.intent.getStringExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA) ?: ""
    }

    private fun getIncorrectMeaning(activity: GrammarDetailsActivity): Boolean {
        return activity.intent.getBooleanExtra(GrammarDetailsActivity.INCORRECT_MEANING_EXTRA, false)
    }

    private fun getMistakeIndices(activity: GrammarDetailsActivity): List<WordIndex> {
        return activity.intent.getParcelableArrayListExtra(GrammarDetailsActivity.MISTAKE_INDICES_EXTRA)
            ?: emptyList()
    }

    private fun getImprovedIndices(activity: GrammarDetailsActivity): List<WordIndex> {
        return activity.intent.getParcelableArrayListExtra(GrammarDetailsActivity.IMPROVED_INDICES_EXTRA)
            ?: emptyList()
    }

    private fun getGrammarTask(activity: GrammarDetailsActivity): String? {
        return activity.intent.getStringExtra(GrammarDetailsActivity.GRAMMAR_TASK)
    }

    private fun getAssignmentText(activity: GrammarDetailsActivity): String? {
        return activity.intent.getStringExtra(GrammarDetailsActivity.ASSIGNMENT_TEXT)
    }

    private fun getSource(activity: GrammarDetailsActivity): Source {
        return activity.intent.getSerializableExtra(GrammarDetailsActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }
}
