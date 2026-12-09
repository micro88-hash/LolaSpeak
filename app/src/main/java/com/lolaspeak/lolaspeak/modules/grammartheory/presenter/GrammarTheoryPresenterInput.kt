package com.lolaspeak.lolaspeak.modules.grammartheory.presenter

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

interface GrammarTheoryPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentGrammarTheory(data: String)
    fun presentActivityResult(nextPractice: GrammarNextPractice)
    fun presentIssueReportModal(contentId: Int)
    fun presentNextButtonState(visible: Boolean)
}
