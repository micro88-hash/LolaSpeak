package com.lolaspeak.lolaspeak.modules.grammartheory.presenter

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
interface GrammarTheoryPresenterInput {

    fun close(): Unit
    fun presentActivityResult(nextPractice: GrammarNextPractice): Unit
    fun presentGrammarTheory(data: String): Unit
    fun presentIssueReportModal(contentId: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentNextButtonState(visible: Boolean): Unit
}
