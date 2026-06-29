package com.lolaspeak.lolaspeak.modules.grammartheory.router;

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTheoryRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/router/GrammarTheoryRouter;", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/router/GrammarTheoryRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/activity/GrammarTheoryActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openIssueReportModal", "contentId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTheoryRouter implements GrammarTheoryRouterInput {
    private final WeakReference<GrammarTheoryActivity> activity;

    public GrammarTheoryRouter(WeakReference<GrammarTheoryActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouterInput
    public void close() {
        GrammarTheoryActivity grammarTheoryActivity = this.activity.get();
        if (grammarTheoryActivity != null) {
            grammarTheoryActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouterInput
    public void openIssueReportModal(int contentId) {
        GrammarTheoryActivity grammarTheoryActivity = this.activity.get();
        if (grammarTheoryActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.GRAMMAR_THEORY, Integer.valueOf(contentId), null, null, null, null, null, null, 4046, null).show(grammarTheoryActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }
}
