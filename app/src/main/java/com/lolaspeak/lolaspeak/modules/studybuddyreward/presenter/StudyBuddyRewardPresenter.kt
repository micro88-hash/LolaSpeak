package com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter

import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import java.lang.ref.WeakReference
import java.util.List
class StudyBuddyRewardPresenter : StudyBuddyRewardPresenterInput {
    private var xi: ,
    fun StudyBuddyRewardPresenter(activity: WeakReference<StudyBuddyRewardActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.close()
    }
    fun presentTryAgainResult(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayTryAgainResult()
    }
    fun presentNextPracticeResult(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayNextPracticeResult()
    }
    fun presentScore(score: Int): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayScore(score)
    }
    fun stopProgressAudio(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.stopProgressAudio()
    }
    fun presentProgressCompletedAudio(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.playProgressCompletedAudio()
    }
    fun presentResultGroups(groups: List<StudyBuddyResultGroup>): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayResultGroups(groups)
    }
    fun presentPaywall(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayWinbackOffer()
    }
    fun presentIssueReportModal(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayIssueReportModal()
    }
    fun presentFeedbackModal(): Unit {
        val studyBuddyRewardActivityInput: StudyBuddyRewardActivityInput = activity.get()
        if (studyBuddyRewardActivityInput != null) {
        studyBuddyRewardActivityInput.displayFeedbackModal()
    }
}
