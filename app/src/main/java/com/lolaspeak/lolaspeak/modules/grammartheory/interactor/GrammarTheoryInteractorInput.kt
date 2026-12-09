package com.lolaspeak.lolaspeak.modules.grammartheory.interactor

interface GrammarTheoryInteractorInput {

    fun initialize()
    fun onPageLoaded()
    fun requestClose()
    fun requestIssue()
    fun requestNextPractice()
}
