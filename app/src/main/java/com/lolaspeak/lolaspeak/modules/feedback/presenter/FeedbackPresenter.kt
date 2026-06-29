package com.lolaspeak.lolaspeak.modules.feedback.presenter

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class FeedbackPresenter : FeedbackPresenterInput {
    private var xi: ,
    fun FeedbackPresenter(fragment: WeakReference<FeedbackFragmentInput>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.close()
    }
    fun setSkipOnDismiss(skipOnDismiss: Boolean): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.setSkipOnDismiss(skipOnDismiss)
    }
    fun presentFeedbackEpisodeUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackEpisodeUI()
    }
    fun presentFeedbackWordsUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackWordsUI()
    }
    fun presentFeedbackStudyBuddyUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackStudyBuddyUI()
    }
    fun presentFeedbackGrammarUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackGrammarUI()
    }
    fun presentFeedbackCourseUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackCourseUI()
    }
    fun presentFeedbackChatUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackChatUI()
    }
    fun presentFeedbackNewJourneyUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayFeedbackNewJourneyUI()
    }
    fun presentReportIssueUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayReportIssueUI()
    }
    fun presentInAppReview(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayInAppReview()
    }
    fun presentGratitudeBanner(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayGratitudeBanner()
    }
    fun presentIncorrectEmailBanner(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayIncorrectEmailBanner()
    }
    fun presentEmailDialog(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayEmailDialog()
    }
    fun presentEmailUI(): Unit {
        val feedbackFragmentInput: FeedbackFragmentInput = fragment.get()
        if (feedbackFragmentInput != null) {
        feedbackFragmentInput.displayEmailUI()
    }
}
