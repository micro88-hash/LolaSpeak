package com.lolaspeak.lolaspeak.modules.grammartheory.activity

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

interface GrammarTheoryActivityInput {

    fun close()
    fun displayLoaderState(visible: Boolean)
    fun displayGrammarTheory(data: String)
    fun displayActivityResult(nextPractice: GrammarNextPractice)
    fun displayIssueReportModal(contentId: Int)
    fun displayNextButtonState(visible: Boolean)
}
