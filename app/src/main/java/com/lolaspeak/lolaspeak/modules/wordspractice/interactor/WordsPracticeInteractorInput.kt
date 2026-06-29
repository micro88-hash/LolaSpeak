package com.lolaspeak.lolaspeak.modules.wordspractice.interactor

import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import java.util.List
interface WordsPracticeInteractorInput {

    fun checkCurrentItem(): Unit
    fun checkSecondLanguage(): Unit
    fun close(): Unit
    fun closeAfterReward(completedIds: List<Integer>): Unit
    fun doNotShowSpeakItems(): Unit
    fun initialize(): Unit
    fun notifyCounterClosed(): Unit
    fun notifyItemsReady(): Unit
    fun onDestroy(): Unit
    fun onPermissionResult(granted: Boolean): Unit
    fun preformExtraRecognition(filepath: String): Unit
    fun processWordsPracticeResult(result: WordsPracticeItemResult): Unit
    fun reportIssue(): Unit
    fun requestCantSpeakHint(): Unit
    fun requestClose(): Unit
    fun requestNextItem(): Unit
    fun requestNextPractice(): Unit
    fun requestSpacedRepetition(): Unit
    fun requestTheory(): Unit
    fun requestWordAudio(wordAudioItem: WordAudioItem): Unit
    fun requestWordAudioDone(): Unit
    fun startRecognition(): Unit
    fun stopRecognition(): Unit
    fun tryAgainFromReward(): Unit
}
