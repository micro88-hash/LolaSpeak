package com.lolaspeak.lolaspeak.modules.wordstolearn.router

interface WordsToLearnRouterInput {
    fun close()
    fun openIssueReportModal(wordId: Int)
}
