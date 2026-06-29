package com.lolaspeak.lolaspeak.modules.grammartheory.presenter

import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import java.lang.ref.WeakReference
class GrammarTheoryPresenter : GrammarTheoryPresenterInput {
    private var xi: ,
    fun GrammarTheoryPresenter(activity: WeakReference<GrammarTheoryActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarTheoryActivityInput: GrammarTheoryActivityInput = activity.get()
        if (grammarTheoryActivityInput != null) {
        grammarTheoryActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val grammarTheoryActivityInput: GrammarTheoryActivityInput = activity.get()
        if (grammarTheoryActivityInput != null) {
        grammarTheoryActivityInput.displayLoaderState(visible)
    }
    fun presentGrammarTheory(data: String): Unit {
        val grammarTheoryActivityInput: GrammarTheoryActivityInput = activity.get()
        if (grammarTheoryActivityInput != null) {
        grammarTheoryActivityInput.displayGrammarTheory(data)
    }
    fun presentActivityResult(nextPractice: GrammarNextPractice): Unit {
        val grammarTheoryActivityInput: GrammarTheoryActivityInput = activity.get()
        if (grammarTheoryActivityInput != null) {
        grammarTheoryActivityInput.displayActivityResult(nextPractice)
    }
    fun presentIssueReportModal(contentId: Int): Unit {
        val grammarTheoryActivityInput: GrammarTheoryActivityInput = activity.get()
        if (grammarTheoryActivityInput != null) {
        grammarTheoryActivityInput.displayIssueReportModal(contentId)
    }
    fun presentNextButtonState(visible: Boolean): Unit {
        val grammarTheoryActivityInput: GrammarTheoryActivityInput = activity.get()
        if (grammarTheoryActivityInput != null) {
        grammarTheoryActivityInput.displayNextButtonState(visible)
    }
}
