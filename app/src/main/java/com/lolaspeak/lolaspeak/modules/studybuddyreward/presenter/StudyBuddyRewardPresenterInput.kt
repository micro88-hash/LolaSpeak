package com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter

import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup

interface StudyBuddyRewardPresenterInput {
    fun close()
    fun presentTryAgainResult()
    fun presentNextPracticeResult()
    fun presentScore(score: Int)
    fun stopProgressAudio()
    fun presentProgressCompletedAudio()
    fun presentResultGroups(groups: List<StudyBuddyResultGroup>)
    fun presentPaywall()
    fun presentWinbackOffer()
    fun presentIssueReportModal()
    fun presentFeedbackModal()
}
