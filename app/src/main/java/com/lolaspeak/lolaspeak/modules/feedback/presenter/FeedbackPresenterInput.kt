package com.lolaspeak.lolaspeak.modules.feedback.presenter

interface FeedbackPresenterInput {
    fun close()
    fun setSkipOnDismiss(skipOnDismiss: Boolean)
    fun presentFeedbackEpisodeUI()
    fun presentFeedbackWordsUI()
    fun presentFeedbackStudyBuddyUI()
    fun presentFeedbackGrammarUI()
    fun presentFeedbackCourseUI()
    fun presentFeedbackChatUI()
    fun presentFeedbackNewJourneyUI()
    fun presentReportIssueUI()
    fun presentInAppReview()
    fun presentGratitudeBanner()
    fun presentIncorrectEmailBanner()
    fun presentEmailDialog()
    fun presentEmailUI()
}
