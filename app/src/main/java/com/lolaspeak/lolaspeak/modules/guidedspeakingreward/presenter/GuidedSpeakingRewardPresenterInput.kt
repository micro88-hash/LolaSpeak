package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter

interface GuidedSpeakingRewardPresenterInput {

    fun close()
    fun presentTryAgain()
    fun presentInitialData(phrasesCount: Int)
    fun presentScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int)
    fun stopProgressAudio()
    fun presentProgressCompletedAudio()
}
