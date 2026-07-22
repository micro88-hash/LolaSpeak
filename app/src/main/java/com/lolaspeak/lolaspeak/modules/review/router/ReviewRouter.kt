package com.lolaspeak.lolaspeak.modules.review.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity
import java.lang.ref.WeakReference

class ReviewRouter(
    private val activity: WeakReference<ReviewActivity>
) : ReviewRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openIssueReportModal(episodeId: Int) {
        val reviewActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.EPISODES,
            episodeId,
            null,
            null,
            null,
            null,
            null,
            null
        ).show(reviewActivity.supportFragmentManager, FeedbackFragment.TAG)
    }
}
