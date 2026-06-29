package com.lolaspeak.lolaspeak.modules.studybuddyreward.router



interface StudyBuddyRewardRouterInput {

    fun close(): Unit
    fun openFeedbackModal(): Unit
    fun openIssueReportModal(): Unit
    fun openPaywall(): Unit
    fun openWinbackOffer(): Unit
}
