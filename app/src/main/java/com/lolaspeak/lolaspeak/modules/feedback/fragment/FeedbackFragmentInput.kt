package com.lolaspeak.lolaspeak.modules.feedback.fragment

interface FeedbackFragmentInput {
    fun close()
    fun setSkipOnDismiss(skipOnDismiss: Boolean)
    fun displayFeedbackEpisodeUI()
    fun displayFeedbackWordsUI()
    fun displayFeedbackCourseUI()
    fun displayFeedbackChatUI()
    fun displayFeedbackStudyBuddyUI()
    fun displayFeedbackGrammarUI()
    fun displayFeedbackNewJourneyUI()
    fun displayReportIssueUI()
    fun displayEmailUI()
    fun displayInAppReview()
    fun displayGratitudeBanner()
    fun displayIncorrectEmailBanner()
    fun displayEmailDialog()
}
