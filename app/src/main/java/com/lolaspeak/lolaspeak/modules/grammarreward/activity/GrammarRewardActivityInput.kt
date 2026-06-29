package com.lolaspeak.lolaspeak.modules.grammarreward.activity



interface GrammarRewardActivityInput {

    fun closeActivity(): Unit
    fun displayButtons(nextPracticeAvailable: Boolean): Unit
    fun displayNextPractice(): Unit
    fun displayQuality(quality: Int): Unit
    fun displayTitle(title: String): Unit
    fun displayTryAgain(): Unit
    fun playProgressCompletedAudio(): Unit
    fun stopProgressAudio(): Unit
}
