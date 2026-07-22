package com.lolaspeak.lolaspeak.modules.grammartheory.presenter

import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import java.lang.ref.WeakReference

class GrammarTheoryPresenter(
    private val activity: WeakReference<GrammarTheoryActivityInput>
) : GrammarTheoryPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentGrammarTheory(data: String) {
        activity.get()?.displayGrammarTheory(data)
    }

    override fun presentActivityResult(nextPractice: GrammarNextPractice) {
        activity.get()?.displayActivityResult(nextPractice)
    }

    override fun presentIssueReportModal(contentId: Int) {
        activity.get()?.displayIssueReportModal(contentId)
    }

    override fun presentNextButtonState(visible: Boolean) {
        activity.get()?.displayNextButtonState(visible)
    }
}
