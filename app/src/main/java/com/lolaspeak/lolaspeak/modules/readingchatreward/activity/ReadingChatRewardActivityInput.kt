package com.lolaspeak.lolaspeak.modules.readingchatreward.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason

interface ReadingChatRewardActivityInput {

    fun displayQuality(quality: Int)
    fun displayTitle(title: String)
    fun closeActivity()
    fun displayTryAgain()
    fun stopProgressAudio()
    fun playProgressCompletedAudio()
    fun displayFiveStarRateModal()
    fun displayFeedbackScreen(
        rate: Int,
        itemId: Int,
        containerId: Int?,
        feedbackKind: FeedbackKind,
        reasons: Array<UserComplaintReason>
    )
    fun displayContinueButton()
    fun displayGratitudeBanner()
    fun displayRepeatWithGuidedSpeaking()
    fun displayGuidedSpeakingButtons()
}
