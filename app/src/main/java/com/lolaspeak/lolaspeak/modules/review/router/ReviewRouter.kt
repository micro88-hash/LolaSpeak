package com.lolaspeak.lolaspeak.modules.review.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity
import java.lang.ref.WeakReference
class ReviewRouter : ReviewRouterInput {
    private var xi: ,
    fun ReviewRouter(activity: WeakReference<ReviewActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val reviewActivity: ReviewActivity = activity.get()
        if (reviewActivity != null) {
        reviewActivity.finish()
    }
    fun openIssueReportModal(episodeId: Int): Unit {
        val reviewActivity: ReviewActivity = activity.get()
        if (reviewActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.EPISODES, Integer.valueOf(episodeId), null, null, null, null, null, null, 4046, null).show(reviewActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
}
