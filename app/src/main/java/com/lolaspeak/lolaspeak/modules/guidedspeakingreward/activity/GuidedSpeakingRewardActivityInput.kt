package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity

interface GuidedSpeakingRewardActivityInput {

    fun close()
    fun displayTryAgain()
    fun displayInitialData(phrasesCount: Int)
    fun displayScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int)
    fun stopProgressAudio()
    fun playProgressCompletedAudio()
}
