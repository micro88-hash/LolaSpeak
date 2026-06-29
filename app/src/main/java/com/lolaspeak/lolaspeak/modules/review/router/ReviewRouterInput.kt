package com.lolaspeak.lolaspeak.modules.review.router



interface ReviewRouterInput {

    fun close(): Unit
    fun openIssueReportModal(episodeId: Int): Unit
}
