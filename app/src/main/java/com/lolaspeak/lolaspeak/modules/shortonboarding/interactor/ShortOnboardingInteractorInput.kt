package com.lolaspeak.lolaspeak.modules.shortonboarding.interactor



interface ShortOnboardingInteractorInput {

    fun initialize(): Unit
    fun requestNextPage(): Unit
    fun requestPrevPage(): Unit
}
