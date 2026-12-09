package com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.lang.ref.WeakReference

class CancelSubscriptionPresenter(
    private val activity: WeakReference<CancelSubscriptionActivityInput>
) : CancelSubscriptionPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>) {
        activity.get()?.displayCancellationReasons(reasons)
    }

    override fun presentContinueButtonState(enabled: Boolean) {
        activity.get()?.displayContinueButtonState(enabled)
    }

    override fun presentConfirmationAlert() {
        activity.get()?.displayConfirmationAlert()
    }

    override fun presentStoreInstructions() {
        activity.get()?.displayStoreInstructions()
    }

    override fun presentWebInstructions() {
        activity.get()?.displayWebInstructions()
    }

    override fun presentGooglePlayStartScreen() {
        activity.get()?.displayGooglePlayStartScreen()
    }
}
