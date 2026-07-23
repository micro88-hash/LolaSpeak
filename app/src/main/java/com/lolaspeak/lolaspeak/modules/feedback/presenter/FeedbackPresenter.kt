package com.lolaspeak.lolaspeak.modules.feedback.presenter

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
import java.lang.ref.WeakReference

class FeedbackPresenter(
    private val fragment: WeakReference<FeedbackFragmentInput>
) : FeedbackPresenterInput {

    override fun close() {
        fragment.get()?.close()
    }

    override fun setSkipOnDismiss(skipOnDismiss: Boolean) {
        fragment.get()?.setSkipOnDismiss(skipOnDismiss)
    }

    override fun presentFeedbackEpisodeUI() {
        fragment.get()?.displayFeedbackEpisodeUI()
    }

    override fun presentFeedbackWordsUI() {
        fragment.get()?.displayFeedbackWordsUI()
    }

    override fun presentFeedbackStudyBuddyUI() {
        fragment.get()?.displayFeedbackStudyBuddyUI()
    }

    override fun presentFeedbackGrammarUI() {
        fragment.get()?.displayFeedbackGrammarUI()
    }

    override fun presentFeedbackCourseUI() {
        fragment.get()?.displayFeedbackCourseUI()
    }

    override fun presentFeedbackChatUI() {
        fragment.get()?.displayFeedbackChatUI()
    }

    override fun presentFeedbackNewJourneyUI() {
        fragment.get()?.displayFeedbackNewJourneyUI()
    }

    override fun presentReportIssueUI() {
        fragment.get()?.displayReportIssueUI()
    }

    override fun presentInAppReview() {
        fragment.get()?.displayInAppReview()
    }

    override fun presentGratitudeBanner() {
        fragment.get()?.displayGratitudeBanner()
    }

    override fun presentIncorrectEmailBanner() {
        fragment.get()?.displayIncorrectEmailBanner()
    }

    override fun presentEmailDialog() {
        fragment.get()?.displayEmailDialog()
    }

    override fun presentEmailUI() {
        fragment.get()?.displayEmailUI()
    }
}
