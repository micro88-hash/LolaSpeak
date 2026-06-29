package com.lolaspeak.lolaspeak.modules.wordstolearn.router



interface WordsToLearnRouterInput {

    fun close(): Unit
    fun openIssueReportModal(wordId: Int): Unit
}
