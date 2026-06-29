package com.lolaspeak.lolaspeak.modules.grammartheory.activity

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
interface GrammarTheoryActivityInput {

    fun close(): Unit
    fun displayActivityResult(nextPractice: GrammarNextPractice): Unit
    fun displayGrammarTheory(data: String): Unit
    fun displayIssueReportModal(contentId: Int): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayNextButtonState(visible: Boolean): Unit
}
