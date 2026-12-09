package com.lolaspeak.lolaspeak.modules.giftactivation.presenter

import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
import java.lang.ref.WeakReference

class GiftActivationPresenter(
    private val activity: WeakReference<GiftActivationActivityInput>
) : GiftActivationPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentApplyButtonState(loading: Boolean) {
        activity.get()?.displayApplyButtonState(loading)
    }

    override fun presentSuccessDialog(totalMonths: Int) {
        activity.get()?.displaySuccessDialog(totalMonths)
    }

    override fun presentFailedDialog() {
        activity.get()?.displayFailedDialog()
    }

    override fun presentSuccessScreen(successVideoUrl: String) {
        activity.get()?.displaySuccessScreen(successVideoUrl)
    }

    override fun presentJourneyScreen() {
        activity.get()?.displayJourneyScreen()
    }
}
