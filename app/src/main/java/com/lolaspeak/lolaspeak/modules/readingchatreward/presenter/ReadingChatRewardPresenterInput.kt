package com.lolaspeak.lolaspeak.modules.readingchatreward.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
interface ReadingChatRewardPresenterInput {

    fun closeActivity(): Unit
    fun presentContinueButton(): Unit
    fun presentFeedbackScreen(rate: Int, itemId: Int, containerId: Integer, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>): Unit
    fun presentFiveStarRateModal(): Unit
    fun presentGratitudeBanner(): Unit
    fun presentGuidedSpeakingButtons(): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentQuality(quality: Int): Unit
    fun presentRepeatWithGuidedSpeaking(): Unit
    fun presentTitle(quality: Int): Unit
    fun presentTryAgain(): Unit
    fun stopProgressAudio(): Unit
}
