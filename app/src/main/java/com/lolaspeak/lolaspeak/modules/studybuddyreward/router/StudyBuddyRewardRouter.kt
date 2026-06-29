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
class StudyBuddyRewardRouter : StudyBuddyRewardRouterInput {
    private var xi: ,
    fun StudyBuddyRewardRouter(activity: WeakReference<StudyBuddyRewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val studyBuddyRewardActivity: StudyBuddyRewardActivity = activity.get()
        if (studyBuddyRewardActivity != null) {
        studyBuddyRewardActivity.finish()
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY)
        val studyBuddyRewardActivity: StudyBuddyRewardActivity = activity.get()
        if (studyBuddyRewardActivity != null) {
        studyBuddyRewardActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val studyBuddyRewardActivity: StudyBuddyRewardActivity = activity.get()
        if (studyBuddyRewardActivity != null) {
        studyBuddyRewardActivity.startActivity(intent)
    }
    fun openIssueReportModal(): Unit {
        val studyBuddyRewardActivity: StudyBuddyRewardActivity = activity.get()
        if (studyBuddyRewardActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.BUDDY, null, null, null, null, null, null, null, 4078, null).show(studyBuddyRewardActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openFeedbackModal(): Unit {
        val studyBuddyRewardActivity: StudyBuddyRewardActivity = activity.get()
        if (studyBuddyRewardActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_STUDY_BUDDY, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(studyBuddyRewardActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
}
