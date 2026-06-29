package com.lolaspeak.lolaspeak.modules.universalfeedback.router

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import java.lang.ref.WeakReference
class UniversalFeedbackRouter : UniversalFeedbackRouterInput {
    private var xi: ,
    fun UniversalFeedbackRouter(activity: WeakReference<UniversalFeedbackActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val universalFeedbackActivity: UniversalFeedbackActivity = activity.get()
        if (universalFeedbackActivity != null) {
        universalFeedbackActivity.finish()
    }
}
