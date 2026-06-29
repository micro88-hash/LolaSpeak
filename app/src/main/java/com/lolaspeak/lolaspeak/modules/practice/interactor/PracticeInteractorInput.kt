package com.lolaspeak.lolaspeak.modules.practice.interactor

import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
interface PracticeInteractorInput {

    fun backToEpisodeInfo(): Unit
    fun destroyServices(): Unit
    fun favoritesClosed(): Unit
    fun initialize(): Unit
    fun notifyModeSettingOpened(): Unit
    fun notifySeekingCompleted(): Unit
    fun notifySettingMenuDismissed(): Unit
    fun onWordClicked(word: String): Unit
    fun reportIssue(): Unit
    fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun requestLeavingEpisode(): Unit
    fun requestPause(): Unit
    fun requestPauseAudio(): Unit
    fun requestPlay(): Unit
    fun requestPlayAudio(): Unit
    fun requestRecognition(): Unit
    fun requestRepeat(): Unit
    fun requestRewindBackward(): Unit
    fun requestRewindForward(): Unit
    fun requestToggleCloseMenu(): Unit
    fun requestToggleSettingMenu(): Unit
    fun requestUpdateSpeed(): Unit
    fun requestWizardClose(): Unit
    fun requestWizardSlowSpeed(): Unit
    fun requestWordsCollectionSelector(): Unit
    fun setActivityPaused(): Unit
    fun setActivityResume(): Unit
    fun setActivityStop(): Unit
    fun setPracticeMode(mode: PracticeMode): Unit
    fun setProgressAudio(milliseconds: Int, duration: Int): Unit
    fun setVideoCompleted(): Unit
    fun setVideoProgress(milliseconds: Int): Unit
    fun switchPhrases(active: Boolean): Unit
    fun switchTranslations(active: Boolean): Unit
    fun toggleShuffleMode(): Unit
    fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult): Unit
}
