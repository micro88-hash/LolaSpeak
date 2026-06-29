package com.lolaspeak.lolaspeak.modules.pronunciation.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
interface PronunciationInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun onNativeSpeakerNormal(): Unit
    fun onNativeSpeakerSlow(): Unit
    fun onTranslationViewed(): Unit
    fun onWordClicked(word: String): Unit
    fun playRecordedAudio(): Unit
    fun reportIssue(): Unit
    fun requestClose(): Unit
    fun requestDifficulty(isBeginnerModel: Boolean): Unit
    fun requestDifficultyWizardClose(): Unit
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun requestNextPhrase(): Unit
    fun requestNormalDifficultyWizard(): Unit
    fun requestPrevPhrase(): Unit
    fun requestPronunciationDetails(): Unit
    fun requestWordsCollectionSelector(): Unit
    fun setCurrentPhraseIndex(index: Int): Unit
    fun startRecording(): Unit
    fun stopCurrentRecording(): Unit
    fun stopRecordedAudio(): Unit
    fun toggleRecording(): Unit
}
