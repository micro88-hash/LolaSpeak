package com.lolaspeak.lolaspeak.modules.giftactivation.presenter

interface GiftActivationPresenterInput {
    fun close()
    fun presentApplyButtonState(loading: Boolean)
    fun presentSuccessDialog(totalMonths: Int)
    fun presentFailedDialog()
    fun presentSuccessScreen(successVideoUrl: String)
    fun presentJourneyScreen()
}
