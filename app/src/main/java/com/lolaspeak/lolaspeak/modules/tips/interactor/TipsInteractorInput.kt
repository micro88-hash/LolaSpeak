package com.lolaspeak.lolaspeak.modules.tips.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
interface TipsInteractorInput {

    fun closeButtonClicked(): Unit
    fun closeModule(): Unit
    fun favoritesClosed(): Unit
    fun initialize(): Unit
    fun onPermissionsGranted(): Unit
    fun onWordClicked(word: String): Unit
    fun playAgain(): Unit
    fun reportIssue(): Unit
    fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun requestChangeSubtitlesState(value: Boolean): Unit
    fun requestChangeTranslationsState(value: Boolean): Unit
    fun requestNextRecommendedVideo(): Unit
    fun requestNextVideo(): Unit
    fun requestPause(): Unit
    fun requestPlay(): Unit
    fun requestPrevVideo(): Unit
    fun requestRecognition(): Unit
    fun requestRewindBackward(): Unit
    fun requestRewindForward(): Unit
    fun requestSettingsMenu(): Unit
    fun requestStartNextVideoTimer(): Unit
    fun requestStopNextVideoTimer(): Unit
    fun requestUpdateSpeed(): Unit
    fun requestWordsCollectionSelector(): Unit
    fun setProgress(progress: Int, duration: Int): Unit
}
