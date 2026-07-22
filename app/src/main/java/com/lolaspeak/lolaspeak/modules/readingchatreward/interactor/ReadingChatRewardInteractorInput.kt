package com.lolaspeak.lolaspeak.modules.readingchatreward.interactor

interface ReadingChatRewardInteractorInput {

    fun notifyProgressAnimationEnd(x: Double, y: Double)
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double)
    fun requestInitialData()
    fun requestToCloseActivity()
    fun requestToRepeat()
    fun processFiveStarRateResult(feedbackResult: Int)
    fun requestGratitudeBanner()
    fun requestContinueButton()
    fun requestToRepeatWithGuidedSpeaking()
}
