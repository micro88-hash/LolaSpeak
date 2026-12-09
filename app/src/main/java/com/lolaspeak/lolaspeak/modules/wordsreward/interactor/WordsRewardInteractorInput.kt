package com.lolaspeak.lolaspeak.modules.wordsreward.interactor

interface WordsRewardInteractorInput {

    fun initialize()
    fun requestToClose()
    fun notifyProgressAnimationEnd(x: Double, y: Double)
}
