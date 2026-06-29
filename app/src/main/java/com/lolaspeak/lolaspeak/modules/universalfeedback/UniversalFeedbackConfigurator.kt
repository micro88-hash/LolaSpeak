package com.lolaspeak.lolaspeak.modules.universalfeedback

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractor
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenter
import com.lolaspeak.lolaspeak.modules.universalfeedback.router.UniversalFeedbackRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.io.Serializable
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.ArraysKt
object UniversalFeedbackConfigurator {
    private var xi: ,
    fun getRate(activity: UniversalFeedbackActivity): Int {
        return activity.getIntent().getIntExtra(UniversalFeedbackActivity.RATE_EXTRA, 0)
    }
    fun getItemId(activity: UniversalFeedbackActivity): Int {
        return activity.getIntent().getIntExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, 0)
    }
    fun getContainerId(activity: UniversalFeedbackActivity): Integer {
        if (activity.getIntent().hasExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA)) {
        return Integer.valueOf(activity.getIntent().getIntExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, 0))
        return null
    }
    fun getFeedbackKind(activity: UniversalFeedbackActivity): FeedbackKind {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind")
        return (FeedbackKind) serializableExtra
    }
    fun getReasons(activity: UniversalFeedbackActivity): List<UserComplaintReason> {
        UserComplaintReason[] userComplaintReasonArr
        try {
        val serializableExtra: Any = activity.getIntent().getSerializableExtra(UniversalFeedbackActivity.REASONS_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.Array<com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason>")
        userComplaintReasonArr = (UserComplaintReason[]) serializableExtra
        } catch (Exception unused) {
        userComplaintReasonArr = UserComplaintReason[0]
        return toList(userComplaintReasonArr)
    }
}
