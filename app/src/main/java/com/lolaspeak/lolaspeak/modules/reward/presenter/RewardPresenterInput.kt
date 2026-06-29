package com.lolaspeak.lolaspeak.modules.reward.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
interface RewardPresenterInput {

    fun closeActivity(): Unit
    fun presentCongratulationVideo(): Unit
    fun presentDescription(quality: Int, episodesCount: Int, finishedEpisodesCount: Int, animationPositionX: Double, animationPositionY: Double): Unit
    fun presentModuleAsPracticeReward(): Unit
    fun presentNewPronunciationScore(newScore: Int): Unit
    fun presentOscarProgress(episodesCount: Int, finishedEpisodesCount: Int): Unit
    fun presentPlayExampleAudio(audio: SmoothnessIntonationAudio): Unit
    fun presentProgressCompletedAudio(): Unit
    fun presentPronunciation(episodeId: Int): Unit
    fun presentPronunciationScore(score: Int): Unit
    fun presentPronunciationScoreScreen(): Unit
    fun presentQuality(quality: Int, isOscarMode: Boolean): Unit
    fun presentSmoothnessIntonationScreen(smoothness: Int, intonation: Int): Unit
    fun presentStopExampleAudio(): Unit
    fun presentTitle(quality: Int, isOscarMode: Boolean): Unit
    fun presentTryAgain(): Unit
    fun presentUpdatedPronunciationScoreScreen(): Unit
    fun stopProgressAudio(): Unit
}
