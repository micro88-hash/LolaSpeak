package com.lolaspeak.lolaspeak.modules.studybuddyreward.activity

import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import java.util.List
interface StudyBuddyRewardActivityInput {

    fun close(): Unit
    fun displayFeedbackModal(): Unit
    fun displayIssueReportModal(): Unit
    fun displayNextPracticeResult(): Unit
    fun displayPaywall(): Unit
    fun displayResultGroups(groups: List<StudyBuddyResultGroup>): Unit
    fun displayScore(score: Int): Unit
    fun displayTryAgainResult(): Unit
    fun displayWinbackOffer(): Unit
    fun playProgressCompletedAudio(): Unit
    fun stopProgressAudio(): Unit
}
