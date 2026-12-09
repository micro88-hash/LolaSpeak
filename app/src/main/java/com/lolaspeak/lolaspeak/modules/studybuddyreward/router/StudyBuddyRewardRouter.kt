package com.lolaspeak.lolaspeak.modules.studybuddyreward.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class StudyBuddyRewardRouter(
    private val activity: WeakReference<StudyBuddyRewardActivity>
) : StudyBuddyRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.BUDDY)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.BUDDY)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }

    override fun openIssueReportModal() {
        val studyBuddyRewardActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            contentType = IssueReportSource.BUDDY
        ).show(studyBuddyRewardActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openFeedbackModal() {
        val studyBuddyRewardActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.FEEDBACK_STUDY_BUDDY
        ).show(studyBuddyRewardActivity.supportFragmentManager, FeedbackFragment.TAG)
    }
}
