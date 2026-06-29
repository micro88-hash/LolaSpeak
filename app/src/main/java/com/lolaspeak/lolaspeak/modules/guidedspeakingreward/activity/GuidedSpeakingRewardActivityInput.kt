package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity



interface GuidedSpeakingRewardActivityInput {

    fun close(): Unit
    fun displayInitialData(phrasesCount: Int): Unit
    fun displayScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit
    fun displayTryAgain(): Unit
    fun playProgressCompletedAudio(): Unit
    fun stopProgressAudio(): Unit
}
