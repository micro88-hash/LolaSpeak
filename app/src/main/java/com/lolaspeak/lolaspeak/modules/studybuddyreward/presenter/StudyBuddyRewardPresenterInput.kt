package com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter

import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import java.util.List
interface StudyBuddyRewardPresenterInput {

    fun close(): Unit
    fun presentFeedbackModal(): Unit
    fun presentIssueReportModal(): Unit
    fun presentNextPracticeResult(): Unit
    fun presentPaywall(): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentResultGroups(groups: List<StudyBuddyResultGroup>): Unit
    fun presentScore(score: Int): Unit
    fun presentTryAgainResult(): Unit
    fun presentWinbackOffer(): Unit
    fun stopProgressAudio(): Unit
}
