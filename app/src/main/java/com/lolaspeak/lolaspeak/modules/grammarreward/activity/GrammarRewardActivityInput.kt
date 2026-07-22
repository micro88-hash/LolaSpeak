package com.lolaspeak.lolaspeak.modules.grammarreward.activity

interface GrammarRewardActivityInput {

    fun displayQuality(quality: Int)
    fun displayButtons(nextPracticeAvailable: Boolean)
    fun displayTitle(title: String)
    fun closeActivity()
    fun displayTryAgain()
    fun displayNextPractice()
    fun stopProgressAudio()
    fun playProgressCompletedAudio()
}
