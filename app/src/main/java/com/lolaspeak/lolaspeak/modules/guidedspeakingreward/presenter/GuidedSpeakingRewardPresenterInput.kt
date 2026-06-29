package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter



interface GuidedSpeakingRewardPresenterInput {

    fun close(): Unit
    fun presentInitialData(phrasesCount: Int): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit
    fun presentTryAgain(): Unit
    fun stopProgressAudio(): Unit
}
