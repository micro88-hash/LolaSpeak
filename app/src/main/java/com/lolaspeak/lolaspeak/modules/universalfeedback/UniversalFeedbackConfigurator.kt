package com.lolaspeak.lolaspeak.modules.universalfeedback

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractor
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenter
import com.lolaspeak.lolaspeak.modules.universalfeedback.router.UniversalFeedbackRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object UniversalFeedbackConfigurator {

    fun configure(activity: UniversalFeedbackActivity) {
        val router = UniversalFeedbackRouter(WeakReference(activity))
        val presenter = UniversalFeedbackPresenter(WeakReference(activity))
        val interactor = UniversalFeedbackInteractor(
            presenter,
            UniversalFeedbackNetworking(NetworkApi.INSTANCE.service),
            getRate(activity),
            getItemId(activity),
            getContainerId(activity),
            getFeedbackKind(activity),
            getReasons(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getRate(activity: UniversalFeedbackActivity): Int {
        return activity.intent.getIntExtra(UniversalFeedbackActivity.RATE_EXTRA, 0)
    }

    private fun getItemId(activity: UniversalFeedbackActivity): Int {
        return activity.intent.getIntExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, 0)
    }

    private fun getContainerId(activity: UniversalFeedbackActivity): Int? {
        if (activity.intent.hasExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA)) {
            return activity.intent.getIntExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, 0)
        }
        return null
    }

    private fun getFeedbackKind(activity: UniversalFeedbackActivity): FeedbackKind {
        return activity.intent.getSerializableExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA) as FeedbackKind
    }

    private fun getReasons(activity: UniversalFeedbackActivity): List<UserComplaintReason> {
        val reasons = try {
            activity.intent.getSerializableExtra(UniversalFeedbackActivity.REASONS_EXTRA) as Array<UserComplaintReason>
        } catch (_: Exception) {
            emptyArray()
        }
        return reasons.toList()
    }
}
