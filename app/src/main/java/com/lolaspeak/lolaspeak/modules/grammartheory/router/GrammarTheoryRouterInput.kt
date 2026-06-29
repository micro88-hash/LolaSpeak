package com.lolaspeak.lolaspeak.modules.grammartheory.router



interface GrammarTheoryRouterInput {

    fun close(): Unit
    fun openIssueReportModal(contentId: Int): Unit
}
