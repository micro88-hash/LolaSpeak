package com.lolaspeak.lolaspeak.modules.reward.presenter

import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio

interface RewardPresenterInput {

    fun presentTitle(quality: Int, isOscarMode: Boolean): Unit
    fun presentDescription(
        quality: Int,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        animationPositionX: Double,
        animationPositionY: Double
    ): Unit
    fun presentModuleAsPracticeReward(): Unit
    fun presentOscarProgress(episodesCount: Int, finishedEpisodesCount: Int): Unit
    fun presentQuality(quality: Int, isOscarMode: Boolean): Unit
    fun presentPronunciationScore(score: Int): Unit
    fun closeActivity(): Unit
    fun presentTryAgain(): Unit
    fun presentCongratulationVideo(): Unit
    fun presentSmoothnessIntonationScreen(smoothness: Int, intonation: Int): Unit
    fun presentPronunciationScoreScreen(): Unit
    fun presentPlayExampleAudio(audio: SmoothnessIntonationAudio): Unit
    fun presentStopExampleAudio(): Unit
    fun presentUpdatedPronunciationScoreScreen(): Unit
    fun presentNewPronunciationScore(newScore: Int): Unit
    fun presentPronunciation(episodeId: Int): Unit
    fun stopProgressAudio(): Unit
    fun presentProgressCompletedAudio(): Unit
}
