package com.lolaspeak.lolaspeak.modules.giftactivation.interactor



interface GiftActivationInteractorInput {

    fun close(): Unit
    fun requestCodeActivation(code: String): Unit
    fun requestJourneyScreen(): Unit
    fun requestSuccessScreen(): Unit
}
