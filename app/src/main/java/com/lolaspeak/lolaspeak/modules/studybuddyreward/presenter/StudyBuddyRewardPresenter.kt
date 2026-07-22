package com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter

import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import java.lang.ref.WeakReference

class StudyBuddyRewardPresenter(
    private val activity: WeakReference<StudyBuddyRewardActivityInput>
) : StudyBuddyRewardPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTryAgainResult() {
        activity.get()?.displayTryAgainResult()
    }

    override fun presentNextPracticeResult() {
        activity.get()?.displayNextPracticeResult()
    }

    override fun presentScore(score: Int) {
        activity.get()?.displayScore(score)
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }

    override fun presentResultGroups(groups: List<StudyBuddyResultGroup>) {
        activity.get()?.displayResultGroups(groups)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentIssueReportModal() {
        activity.get()?.displayIssueReportModal()
    }

    override fun presentFeedbackModal() {
        activity.get()?.displayFeedbackModal()
    }
}
