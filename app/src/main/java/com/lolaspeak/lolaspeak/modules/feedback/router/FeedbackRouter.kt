package com.lolaspeak.lolaspeak.modules.feedback.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import java.lang.ref.WeakReference

class FeedbackRouter(
    private val fragment: WeakReference<FeedbackFragment>
) : FeedbackRouterInput {

    override fun close() {
        fragment.get()?.dismiss()
    }

    override fun openEmailDialog() {
        val feedbackFragment = fragment.get() ?: return
        FeedbackFragment.newInstance(FeedbackDialogKind.EMAIL)
            .show(feedbackFragment.parentFragmentManager, FeedbackFragment.TAG)
    }
}
