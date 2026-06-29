package com.lolaspeak.lolaspeak.modules.feedback.presenter



interface FeedbackPresenterInput {

    fun close(): Unit
    fun presentEmailDialog(): Unit
    fun presentEmailUI(): Unit
    fun presentFeedbackChatUI(): Unit
    fun presentFeedbackCourseUI(): Unit
    fun presentFeedbackEpisodeUI(): Unit
    fun presentFeedbackGrammarUI(): Unit
    fun presentFeedbackNewJourneyUI(): Unit
    fun presentFeedbackStudyBuddyUI(): Unit
    fun presentFeedbackWordsUI(): Unit
    fun presentGratitudeBanner(): Unit
    fun presentInAppReview(): Unit
    fun presentIncorrectEmailBanner(): Unit
    fun presentReportIssueUI(): Unit
    fun setSkipOnDismiss(skipOnDismiss: Boolean): Unit
}
