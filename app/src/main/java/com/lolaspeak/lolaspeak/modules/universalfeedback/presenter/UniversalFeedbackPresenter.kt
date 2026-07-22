package com.lolaspeak.lolaspeak.modules.universalfeedback.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.lang.ref.WeakReference

class UniversalFeedbackPresenter(
    private val activity: WeakReference<UniversalFeedbackActivityInput>
) : UniversalFeedbackPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentUserComplaintReasons(reasons: List<UserComplaintReasonItem>) {
        activity.get()?.displayUserComplaintReasons(reasons)
    }

    override fun presentNoComplaintReasons() {
        activity.get()?.displayNoComplaintReasons()
    }

    override fun presentContinueButtonState(enabled: Boolean) {
        activity.get()?.displayContinueButtonState(enabled)
    }

    override fun presentActivityResult() {
        activity.get()?.displayActivityResult()
    }
}
