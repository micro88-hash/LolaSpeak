package com.lolaspeak.lolaspeak.modules.grammartheory.interactor



interface GrammarTheoryInteractorInput {

    fun initialize(): Unit
    fun onPageLoaded(): Unit
    fun requestClose(): Unit
    fun requestIssue(): Unit
    fun requestNextPractice(): Unit
}
