package com.lolaspeak.lolaspeak.modules.grammarreward.presenter

interface GrammarRewardPresenterInput {
    fun presentTitle(quality: Int)
    fun presentQuality(quality: Int)
    fun presentButtons(nextPracticeAvailable: Boolean)
    fun closeActivity()
    fun presentTryAgain()
    fun presentNextPractice()
    fun stopProgressAudio()
    fun presentProgressCompletedAudio()
}
