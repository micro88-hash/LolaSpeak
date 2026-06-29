package com.lolaspeak.lolaspeak.modules.grammarreward.presenter



interface GrammarRewardPresenterInput {

    fun closeActivity(): Unit
    fun presentButtons(nextPracticeAvailable: Boolean): Unit
    fun presentNextPractice(): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentQuality(quality: Int): Unit
    fun presentTitle(quality: Int): Unit
    fun presentTryAgain(): Unit
    fun stopProgressAudio(): Unit
}
