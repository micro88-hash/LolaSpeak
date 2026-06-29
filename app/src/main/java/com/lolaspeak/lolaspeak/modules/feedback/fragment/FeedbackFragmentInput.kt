package com.lolaspeak.lolaspeak.modules.feedback.fragment



interface FeedbackFragmentInput {

    fun close(): Unit
    fun displayEmailDialog(): Unit
    fun displayEmailUI(): Unit
    fun displayFeedbackChatUI(): Unit
    fun displayFeedbackCourseUI(): Unit
    fun displayFeedbackEpisodeUI(): Unit
    fun displayFeedbackGrammarUI(): Unit
    fun displayFeedbackNewJourneyUI(): Unit
    fun displayFeedbackStudyBuddyUI(): Unit
    fun displayFeedbackWordsUI(): Unit
    fun displayGratitudeBanner(): Unit
    fun displayInAppReview(): Unit
    fun displayIncorrectEmailBanner(): Unit
    fun displayReportIssueUI(): Unit
    fun setSkipOnDismiss(skipOnDismiss: Boolean): Unit
}
