package com.lolaspeak.lolaspeak.modules.giftactivation.activity

interface GiftActivationActivityInput {
    fun close()
    fun displayApplyButtonState(loading: Boolean)
    fun displaySuccessDialog(totalMonths: Int)
    fun displayFailedDialog()
    fun displaySuccessScreen(successVideoUrl: String)
    fun displayJourneyScreen()
}
