package com.lolaspeak.lolaspeak.modules.giftactivation.activity



interface GiftActivationActivityInput {

    fun close(): Unit
    fun displayApplyButtonState(loading: Boolean): Unit
    fun displayFailedDialog(): Unit
    fun displayJourneyScreen(): Unit
    fun displaySuccessDialog(totalMonths: Int): Unit
    fun displaySuccessScreen(successVideoUrl: String): Unit
}
