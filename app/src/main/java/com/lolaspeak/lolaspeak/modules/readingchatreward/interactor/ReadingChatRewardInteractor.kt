package com.lolaspeak.lolaspeak.modules.readingchatreward.interactor

import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
class ReadingChatRewardInteractor : ReadingChatRewardInteractorInput, CoroutineScope {
    private var xi: ,
    private val challengeId: Integer
    private val chatId: Int
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: ReadingChatRewardPresenterInput
    private val quality: Int
    private val showGuidedSpeakingButtons: Boolean
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun ReadingChatRewardInteractor(presenter: ReadingChatRewardPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, i: Int, i2: Int, num: Integer, z: Boolean): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        quality = i
        chatId = i2
        challengeId = num
        showGuidedSpeakingButtons = z
    }
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentTitle(quality)
        presenter.presentProgressCompletedAudio()
    }
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
    fun requestInitialData(): Unit {
        presenter.presentQuality(quality)
        if (showGuidedSpeakingButtons) {
        presenter.presentGuidedSpeakingButtons()
        } else {
        requestContinueButton()
    }
    fun processFiveStarRateResult(feedbackResult: Int): Unit {
        UserComplaintReason[] userComplaintReasonArr
        val feedbackKind: FeedbackKind = FeedbackKind.CHAT
        if (feedbackResult < 5) {
        userComplaintReasonArr = UserComplaintReason[]{UserComplaintReason.LESSON_IS_TOO_LONG, UserComplaintReason.LACK_OF_CLARITY, UserComplaintReason.TOO_DIFFICULT, UserComplaintReason.TOO_EASY, UserComplaintReason.SPEECH_RECOGNITION_ISSUES, UserComplaintReason.TECHNICAL_ISSUES}
        } else {
        userComplaintReasonArr = UserComplaintReason[0]
        presenter.presentFeedbackScreen(feedbackResult, chatId, challengeId, feedbackKind, userComplaintReasonArr)
    }
    fun requestGratitudeBanner(): Unit {
        presenter.presentGratitudeBanner()
    }
    fun requestContinueButton(): Unit {
        presenter.presentContinueButton()
    }
    fun requestToRepeatWithGuidedSpeaking(): Unit {
        presenter.presentRepeatWithGuidedSpeaking()
    }
    fun requestToCloseActivity(): Unit {
        presenter.closeActivity()
    }
    fun requestToRepeat(): Unit {
        presenter.presentTryAgain()
    }
}
