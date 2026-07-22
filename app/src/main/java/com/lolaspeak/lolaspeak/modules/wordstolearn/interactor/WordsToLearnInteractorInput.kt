package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor

interface WordsToLearnInteractorInput {
    fun initialize()
    fun requestToClose()
    fun reportIssue()
    fun skipCurrentWord()
    fun learnCurrentWord()
    fun playCurrentWordSound()
    fun stopCurrentWordSound()
    fun requestScrollToCurrentWord()
    fun requestPracticeIfNoMoreWords()
}
