package com.lolaspeak.lolaspeak.modules.tips.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface TipsInteractorInput {

    fun closeButtonClicked()
    fun closeModule()
    fun favoritesClosed()
    fun initialize()
    fun onPermissionsGranted()
    fun onWordClicked(word: String)
    fun playAgain()
    fun reportIssue()
    fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int)
    fun requestChangeSubtitlesState(value: Boolean)
    fun requestChangeTranslationsState(value: Boolean)
    fun requestNextRecommendedVideo()
    fun requestNextVideo()
    fun requestPause()
    fun requestPlay()
    fun requestPrevVideo()
    fun requestRecognition()
    fun requestRewindBackward()
    fun requestRewindForward()
    fun requestSettingsMenu()
    fun requestStartNextVideoTimer()
    fun requestStopNextVideoTimer()
    fun requestUpdateSpeed()
    fun requestWordsCollectionSelector()
    fun setProgress(progress: Int, duration: Int)
}
