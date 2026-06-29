package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor



interface EpisodeInfoInteractorInput {

    fun onOscarRequested(): Unit
    fun onPracticeRequested(): Unit
    fun onPronunciationRequested(): Unit
    fun onRecordingRequested(): Unit
    fun onResume(): Unit
    fun onTipsRequested(): Unit
    fun requestCloseActivity(): Unit
}
