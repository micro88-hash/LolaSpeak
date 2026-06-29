package com.lolaspeak.lolaspeak.modules.readingchatreward.interactor



interface ReadingChatRewardInteractorInput {

    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit
    fun processFiveStarRateResult(feedbackResult: Int): Unit
    fun requestContinueButton(): Unit
    fun requestGratitudeBanner(): Unit
    fun requestInitialData(): Unit
    fun requestToCloseActivity(): Unit
    fun requestToRepeat(): Unit
    fun requestToRepeatWithGuidedSpeaking(): Unit
}
