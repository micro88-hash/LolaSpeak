package com.lolaspeak.lolaspeak.modules.giftactivation.interactor

interface GiftActivationInteractorInput {
    fun close()
    fun requestCodeActivation(code: String)
    fun requestSuccessScreen()
    fun requestJourneyScreen()
}
