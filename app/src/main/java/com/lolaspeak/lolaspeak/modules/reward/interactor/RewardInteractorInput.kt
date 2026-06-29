package com.lolaspeak.lolaspeak.modules.reward.interactor

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
interface RewardInteractorInput {

    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit
    fun notifyPronunciationProgressAnimationEnd(x: Double, y: Double): Unit
    fun openPronunciation(): Unit
    fun requestInitialData(): Unit
    fun requestNewPronunciationScore(newScore: Int): Unit
    fun requestPlayExampleAudio(audio: SmoothnessIntonationAudio): Unit
    fun requestPronunciationScoreScreen(): Unit
    fun requestSmoothnessIntonationScreen(): Unit
    fun requestStopExampleAudio(): Unit
    fun requestToCloseActivity(): Unit
    fun requestToRepeat(): Unit
    fun requestToSkipPronunciation(): Unit
    fun requestUpdatedPronunciationScoreScreen(): Unit
}
