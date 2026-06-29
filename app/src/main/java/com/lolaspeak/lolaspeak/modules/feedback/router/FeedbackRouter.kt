package com.lolaspeak.lolaspeak.modules.feedback.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class FeedbackRouter : FeedbackRouterInput {
    private var xi: ,
    fun FeedbackRouter(fragment: WeakReference<FeedbackFragment>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val feedbackFragment: FeedbackFragment = fragment.get()
        if (feedbackFragment != null) {
        feedbackFragment.dismiss()
    }
    fun openEmailDialog(): Unit {
        val feedbackFragment: FeedbackFragment = fragment.get()
        if (feedbackFragment != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.EMAIL, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(feedbackFragment.getParentFragmentManager(), FeedbackFragment.TAG)
    }
}
