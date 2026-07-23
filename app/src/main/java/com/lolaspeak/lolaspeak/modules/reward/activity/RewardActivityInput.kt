package com.lolaspeak.lolaspeak.modules.reward.activity

import android.text.Spannable

interface RewardActivityInput {

    fun displayQuality(quality: Int, isOscarMode: Boolean): Unit
    fun displayPronunciationScore(score: Int): Unit
    fun displayNewPronunciationScore(newScore: Int): Unit
    fun displayModuleAsPracticeReward(): Unit
    fun displayTitle(title: String): Unit
    fun displayOscarProgress(progress: Int, withAnimation: Boolean): Unit
    fun animateNegativeScript(spannable: Spannable): Unit
    fun animatePositiveScript(spannable: Spannable, animationPositionX: Double, animationPositionY: Double): Unit
    fun closeActivity(): Unit
    fun displayTryAgain(): Unit
    fun displayCongratulationVideo(): Unit
    fun displaySmoothnessIntonationScreen(smoothness: Int, intonation: Int): Unit
    fun displayPronunciationScoreScreen(): Unit
    fun displayUpdatedPronunciationScoreScreen(): Unit
    fun displayStopExampleAudio(): Unit
    fun displayPlayingChoppyState(): Unit
    fun displayPlayingFluentState(): Unit
    fun displayPlayingMonotoneState(): Unit
    fun displayPlayingExpressiveState(): Unit
    fun displayPronunciation(episodeId: Int): Unit
    fun stopProgressAudio(): Unit
    fun playProgressCompletedAudio(): Unit
}
