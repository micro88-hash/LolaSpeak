package com.lolaspeak.lolaspeak.modules.giftactivation.presenter

import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
import java.lang.ref.WeakReference
class GiftActivationPresenter : GiftActivationPresenterInput {
    private var xi: ,
    fun GiftActivationPresenter(activity: WeakReference<GiftActivationActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val giftActivationActivityInput: GiftActivationActivityInput = activity.get()
        if (giftActivationActivityInput != null) {
        giftActivationActivityInput.close()
    }
    fun presentApplyButtonState(loading: Boolean): Unit {
        val giftActivationActivityInput: GiftActivationActivityInput = activity.get()
        if (giftActivationActivityInput != null) {
        giftActivationActivityInput.displayApplyButtonState(loading)
    }
    fun presentSuccessDialog(totalMonths: Int): Unit {
        val giftActivationActivityInput: GiftActivationActivityInput = activity.get()
        if (giftActivationActivityInput != null) {
        giftActivationActivityInput.displaySuccessDialog(totalMonths)
    }
    fun presentFailedDialog(): Unit {
        val giftActivationActivityInput: GiftActivationActivityInput = activity.get()
        if (giftActivationActivityInput != null) {
        giftActivationActivityInput.displayFailedDialog()
    }
    fun presentSuccessScreen(successVideoUrl: String): Unit {
        val giftActivationActivityInput: GiftActivationActivityInput = activity.get()
        if (giftActivationActivityInput != null) {
        giftActivationActivityInput.displaySuccessScreen(successVideoUrl)
    }
    fun presentJourneyScreen(): Unit {
        val giftActivationActivityInput: GiftActivationActivityInput = activity.get()
        if (giftActivationActivityInput != null) {
        giftActivationActivityInput.displayJourneyScreen()
    }
}
