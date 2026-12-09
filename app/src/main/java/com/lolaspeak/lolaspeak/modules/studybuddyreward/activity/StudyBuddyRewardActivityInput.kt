package com.lolaspeak.lolaspeak.modules.studybuddyreward.activity

import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup

interface StudyBuddyRewardActivityInput {
    fun close()
    fun displayTryAgainResult()
    fun displayNextPracticeResult()
    fun displayScore(score: Int)
    fun stopProgressAudio()
    fun playProgressCompletedAudio()
    fun displayResultGroups(groups: List<StudyBuddyResultGroup>)
    fun displayPaywall()
    fun displayWinbackOffer()
    fun displayIssueReportModal()
    fun displayFeedbackModal()
}
