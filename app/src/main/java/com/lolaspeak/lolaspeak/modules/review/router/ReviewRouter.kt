package com.lolaspeak.lolaspeak.modules.review.router;

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/router/ReviewRouter;", "Lcom/lolaspeak/lolaspeak/modules/review/router/ReviewRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/review/activity/ReviewActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openIssueReportModal", "episodeId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReviewRouter implements ReviewRouterInput {
    private final WeakReference<ReviewActivity> activity;

    public ReviewRouter(WeakReference<ReviewActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.router.ReviewRouterInput
    public void close() {
        ReviewActivity reviewActivity = this.activity.get();
        if (reviewActivity != null) {
            reviewActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.router.ReviewRouterInput
    public void openIssueReportModal(int episodeId) {
        ReviewActivity reviewActivity = this.activity.get();
        if (reviewActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.EPISODES, Integer.valueOf(episodeId), null, null, null, null, null, null, 4046, null).show(reviewActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }
}
