package com.lolaspeak.lolaspeak.modules.freespeakingreward.activity



interface FreeSpeakingRewardActivityInput {

    fun close(): Unit
    fun displayPaywall(): Unit
    fun displayScores(score: Int, nativeness: Int, level: String): Unit
    fun displayTasks(totalTasks: Int, completedTasks: Int): Unit
    fun displayTryAgain(): Unit
    fun displayWinbackOffer(): Unit
    fun displayWordsSpoken(wordsCount: Int): Unit
    fun playProgressCompletedAudio(): Unit
    fun stopProgressAudio(): Unit
}
