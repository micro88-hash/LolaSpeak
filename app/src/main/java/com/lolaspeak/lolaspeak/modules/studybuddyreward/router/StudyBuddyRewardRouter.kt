package com.lolaspeak.lolaspeak.modules.studybuddyreward.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyRewardRouter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/router/StudyBuddyRewardRouter;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/router/StudyBuddyRewardRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openPaywall", "openWinbackOffer", "openIssueReportModal", "openFeedbackModal", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyRewardRouter implements StudyBuddyRewardRouterInput {
    private final WeakReference<StudyBuddyRewardActivity> activity;

    public StudyBuddyRewardRouter(WeakReference<StudyBuddyRewardActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput
    public void close() {
        StudyBuddyRewardActivity studyBuddyRewardActivity = this.activity.get();
        if (studyBuddyRewardActivity != null) {
            studyBuddyRewardActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY);
        StudyBuddyRewardActivity studyBuddyRewardActivity = this.activity.get();
        if (studyBuddyRewardActivity != null) {
            studyBuddyRewardActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        StudyBuddyRewardActivity studyBuddyRewardActivity = this.activity.get();
        if (studyBuddyRewardActivity != null) {
            studyBuddyRewardActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput
    public void openIssueReportModal() {
        StudyBuddyRewardActivity studyBuddyRewardActivity = this.activity.get();
        if (studyBuddyRewardActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.BUDDY, null, null, null, null, null, null, null, 4078, null).show(studyBuddyRewardActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput
    public void openFeedbackModal() {
        StudyBuddyRewardActivity studyBuddyRewardActivity = this.activity.get();
        if (studyBuddyRewardActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_STUDY_BUDDY, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(studyBuddyRewardActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }
}
