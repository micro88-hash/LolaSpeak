package com.lolaspeak.lolaspeak.modules.review.router

interface ReviewRouterInput {
    fun close()
    fun openIssueReportModal(episodeId: Int)
}
