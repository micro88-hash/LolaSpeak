package com.lolaspeak.lolaspeak.modules.estimatedresults.interactor



interface EstimatedResultsInteractorInput {

    fun initialize(): Unit
    fun onPageSelected(position: Int): Unit
    fun requestNext(): Unit
    fun requestPrevious(): Unit
}
