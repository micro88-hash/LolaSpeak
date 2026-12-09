package com.lolaspeak.lolaspeak.modules.freespeakingreward.activity

interface FreeSpeakingRewardActivityInput {

    fun close()
    fun displayTryAgain()
    fun displayScores(score: Int, nativeness: Int, level: String)
    fun stopProgressAudio()
    fun playProgressCompletedAudio()
    fun displayTasks(totalTasks: Int, completedTasks: Int)
    fun displayWordsSpoken(wordsCount: Int)
    fun displayPaywall()
    fun displayWinbackOffer()
}
