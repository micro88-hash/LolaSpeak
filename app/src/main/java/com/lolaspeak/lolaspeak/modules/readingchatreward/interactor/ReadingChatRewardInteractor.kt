package com.lolaspeak.lolaspeak.modules.readingchatreward.interactor

import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

class ReadingChatRewardInteractor(
    private val presenter: ReadingChatRewardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val quality: Int,
    private val chatId: Int,
    private val challengeId: Int?,
    private val showGuidedSpeakingButtons: Boolean
) : ReadingChatRewardInteractorInput, CoroutineScope by MainScope() {

    override fun notifyProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentTitle(quality)
        presenter.presentProgressCompletedAudio()
    }

    override fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }

    override fun requestInitialData() {
        presenter.presentQuality(quality)
        if (showGuidedSpeakingButtons) {
            presenter.presentGuidedSpeakingButtons()
        } else {
            requestContinueButton()
        }
    }

    override fun processFiveStarRateResult(feedbackResult: Int) {
        val feedbackKind = FeedbackKind.CHAT
        val reasons = if (feedbackResult < 5) {
            arrayOf(
                UserComplaintReason.LESSON_IS_TOO_LONG,
                UserComplaintReason.LACK_OF_CLARITY,
                UserComplaintReason.TOO_DIFFICULT,
                UserComplaintReason.TOO_EASY,
                UserComplaintReason.SPEECH_RECOGNITION_ISSUES,
                UserComplaintReason.TECHNICAL_ISSUES
            )
        } else {
            emptyArray()
        }
        presenter.presentFeedbackScreen(
            feedbackResult,
            chatId,
            challengeId,
            feedbackKind,
            reasons
        )
    }

    override fun requestGratitudeBanner() {
        presenter.presentGratitudeBanner()
    }

    override fun requestContinueButton() {
        presenter.presentContinueButton()
    }

    override fun requestToRepeatWithGuidedSpeaking() {
        presenter.presentRepeatWithGuidedSpeaking()
    }

    override fun requestToCloseActivity() {
        presenter.closeActivity()
    }

    override fun requestToRepeat() {
        presenter.presentTryAgain()
    }
}
