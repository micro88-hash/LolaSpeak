package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor

interface EpisodeInfoInteractorInput {

    fun onPracticeRequested(): Unit
    fun onOscarRequested(): Unit
    fun onTipsRequested(): Unit
    fun onPronunciationRequested(): Unit
    fun onRecordingRequested(): Unit
    fun onResume(): Unit
    fun requestCloseActivity(): Unit
}
