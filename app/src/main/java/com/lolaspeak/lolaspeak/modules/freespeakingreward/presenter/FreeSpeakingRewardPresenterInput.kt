package com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter

interface FreeSpeakingRewardPresenterInput {

    fun close()
    fun presentTryAgain()
    fun presentScores(score: Int, nativeness: Int, level: String)
    fun stopProgressAudio()
    fun presentProgressCompletedAudio()
    fun presentTasks(totalTasks: Int, completedTasks: Int)
    fun presentWordsSpoken(wordsSpoken: Int)
    fun presentPaywall()
    fun presentWinbackOffer()
}
