package com.lolaspeak.lolaspeak.modules.practice.interactor

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult

interface PracticeInteractorInput {

    fun initialize(): Unit
    fun setVideoProgress(milliseconds: Int): Unit
    fun setPracticeMode(mode: PracticeMode): Unit
    fun requestPause(): Unit
    fun requestPlay(): Unit
    fun destroyServices(): Unit
    fun setActivityPaused(): Unit
    fun setActivityResume(): Unit
    fun setActivityStop(): Unit
    fun requestRecognition(): Unit
    fun requestRewindBackward(): Unit
    fun requestUpdateSpeed(): Unit
    fun requestPlayAudio(): Unit
    fun requestPauseAudio(): Unit
    fun setProgressAudio(milliseconds: Int, duration: Int): Unit
    fun requestToggleSettingMenu(): Unit
    fun notifySettingMenuDismissed(): Unit
    fun requestToggleCloseMenu(): Unit
    fun requestLeavingEpisode(): Unit
    fun switchTranslations(active: Boolean): Unit
    fun switchPhrases(active: Boolean): Unit
    fun setVideoCompleted(): Unit
    fun backToEpisodeInfo(): Unit
    fun notifySeekingCompleted(): Unit
    fun toggleShuffleMode(): Unit
    fun requestRewindForward(): Unit
    fun notifyModeSettingOpened(): Unit
    fun requestRepeat(): Unit
    fun onWordClicked(word: String): Unit
    fun requestWizardClose(): Unit
    fun requestWizardSlowSpeed(): Unit
    fun reportIssue(): Unit
    fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun favoritesClosed(): Unit
    fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult): Unit
    fun requestWordsCollectionSelector(): Unit
}
