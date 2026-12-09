package com.lolaspeak.lolaspeak.modules.reward.interactor

import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio

interface RewardInteractorInput {

    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit
    fun requestInitialData(): Unit
    fun requestToCloseActivity(): Unit
    fun requestToSkipPronunciation(): Unit
    fun requestToRepeat(): Unit
    fun requestSmoothnessIntonationScreen(): Unit
    fun requestPlayExampleAudio(audio: SmoothnessIntonationAudio): Unit
    fun requestStopExampleAudio(): Unit
    fun requestPronunciationScoreScreen(): Unit
    fun requestUpdatedPronunciationScoreScreen(): Unit
    fun requestNewPronunciationScore(newScore: Int): Unit
    fun openPronunciation(): Unit
}
