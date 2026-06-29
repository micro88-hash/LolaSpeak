package com.lolaspeak.lolaspeak.modules.wordsreward.interactor



interface WordsRewardInteractorInput {

    fun initialize(): Unit
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit
    fun requestToClose(): Unit
}
