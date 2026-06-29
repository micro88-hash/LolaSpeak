package com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter



interface FreeSpeakingRewardPresenterInput {

    fun close(): Unit
    fun presentPaywall(): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentScores(score: Int, nativeness: Int, level: String): Unit
    fun presentTasks(totalTasks: Int, completedTasks: Int): Unit
    fun presentTryAgain(): Unit
    fun presentWinbackOffer(): Unit
    fun presentWordsSpoken(wordsSpoken: Int): Unit
    fun stopProgressAudio(): Unit
}
