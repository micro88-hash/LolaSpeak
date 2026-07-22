package com.lolaspeak.lolaspeak.modules.universalfeedback.router

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import java.lang.ref.WeakReference

class UniversalFeedbackRouter(
    private val activity: WeakReference<UniversalFeedbackActivity>
) : UniversalFeedbackRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
