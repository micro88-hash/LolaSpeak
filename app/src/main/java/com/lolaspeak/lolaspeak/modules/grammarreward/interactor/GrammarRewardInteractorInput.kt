package com.lolaspeak.lolaspeak.modules.grammarreward.interactor



interface GrammarRewardInteractorInput {

    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit
    fun requestInitialData(): Unit
    fun requestToCloseActivity(): Unit
    fun requestToContinue(): Unit
    fun requestToRepeat(): Unit
}
