package com.lolaspeak.lolaspeak.modules.grammarreward.interactor

interface GrammarRewardInteractorInput {

    fun notifyProgressAnimationEnd(x: Double, y: Double)
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double)
    fun requestInitialData()
    fun requestToCloseActivity()
    fun requestToRepeat()
    fun requestToContinue()
}
