package com.lolaspeak.lolaspeak.modules.readingchatreward.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason

interface ReadingChatRewardPresenterInput {

    fun presentTitle(quality: Int)
    fun presentQuality(quality: Int)
    fun closeActivity()
    fun presentTryAgain()
    fun stopProgressAudio()
    fun presentProgressCompletedAudio()
    fun presentFiveStarRateModal()
    fun presentFeedbackScreen(
        rate: Int,
        itemId: Int,
        containerId: Int?,
        feedbackKind: FeedbackKind,
        reasons: Array<UserComplaintReason>
    )
    fun presentGratitudeBanner()
    fun presentContinueButton()
    fun presentRepeatWithGuidedSpeaking()
    fun presentGuidedSpeakingButtons()
}
