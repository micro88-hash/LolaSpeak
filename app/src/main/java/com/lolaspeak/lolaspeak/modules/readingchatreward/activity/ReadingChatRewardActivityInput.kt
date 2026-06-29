package com.lolaspeak.lolaspeak.modules.readingchatreward.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
interface ReadingChatRewardActivityInput {

    fun closeActivity(): Unit
    fun displayContinueButton(): Unit
    fun displayFeedbackScreen(rate: Int, itemId: Int, containerId: Integer, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>): Unit
    fun displayFiveStarRateModal(): Unit
    fun displayGratitudeBanner(): Unit
    fun displayGuidedSpeakingButtons(): Unit
    fun displayQuality(quality: Int): Unit
    fun displayRepeatWithGuidedSpeaking(): Unit
    fun displayTitle(title: String): Unit
    fun displayTryAgain(): Unit
    fun playProgressCompletedAudio(): Unit
    fun stopProgressAudio(): Unit
}
