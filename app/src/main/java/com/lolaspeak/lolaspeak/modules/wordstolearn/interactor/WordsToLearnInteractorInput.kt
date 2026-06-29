package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor



interface WordsToLearnInteractorInput {

    fun initialize(): Unit
    fun learnCurrentWord(): Unit
    fun playCurrentWordSound(): Unit
    fun reportIssue(): Unit
    fun requestPracticeIfNoMoreWords(): Unit
    fun requestScrollToCurrentWord(): Unit
    fun requestToClose(): Unit
    fun skipCurrentWord(): Unit
    fun stopCurrentWordSound(): Unit
}
