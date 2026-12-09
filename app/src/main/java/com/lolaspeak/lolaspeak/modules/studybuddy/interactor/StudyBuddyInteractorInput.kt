package com.lolaspeak.lolaspeak.modules.studybuddy.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface StudyBuddyInteractorInput {

    fun checkMediaVolume(mediaVolumeMuted: Boolean): Unit
    fun initialize(): Unit
    fun initializeAudioRecorder(): Unit
    fun newPracticeFromReward(): Unit
    fun onAudioPlaybackEnded(): Unit
    fun onPermissionResult(granted: Boolean): Unit
    fun releaseAudioRecorder(): Unit
    fun releaseSimpleRecognizer(): Unit
    fun reportIssue(): Unit
    fun requestClose(): Unit
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun requestHint(): Unit
    fun requestHintAudio(): Unit
    fun requestMistakeDetails(): Unit
    fun requestPause(): Unit
    fun requestPermissions(): Unit
    fun requestResume(): Unit
    fun requestSkip(): Unit
    fun requestToRepeatTask(): Unit
    fun requestWordsCollectionSelector(): Unit
    fun trackCloseEvent(): Unit
    fun trackPauseEvent(): Unit
    fun tryAgainFromReward(): Unit
}
