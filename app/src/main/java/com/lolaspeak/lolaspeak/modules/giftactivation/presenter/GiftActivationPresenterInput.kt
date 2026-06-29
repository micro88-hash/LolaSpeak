package com.lolaspeak.lolaspeak.modules.giftactivation.presenter



interface GiftActivationPresenterInput {

    fun close(): Unit
    fun presentApplyButtonState(loading: Boolean): Unit
    fun presentFailedDialog(): Unit
    fun presentJourneyScreen(): Unit
    fun presentSuccessDialog(totalMonths: Int): Unit
    fun presentSuccessScreen(successVideoUrl: String): Unit
}
