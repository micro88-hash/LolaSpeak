package com.lolaspeak.lolaspeak.modules.estimatedresults.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimatedResultsRouter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/router/EstimatedResultsRouter;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/router/EstimatedResultsRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/activity/EstimatedResultsActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openPaywall", "", "closeActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EstimatedResultsRouter implements EstimatedResultsRouterInput {
    private final WeakReference<EstimatedResultsActivity> activity;

    public EstimatedResultsRouter(WeakReference<EstimatedResultsActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FIRST_LAUNCH);
        EstimatedResultsActivity estimatedResultsActivity = this.activity.get();
        if (estimatedResultsActivity != null) {
            estimatedResultsActivity.startActivity(intent);
        }
        EstimatedResultsActivity estimatedResultsActivity2 = this.activity.get();
        if (estimatedResultsActivity2 != null) {
            estimatedResultsActivity2.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouterInput
    public void closeActivity() {
        EstimatedResultsActivity estimatedResultsActivity = this.activity.get();
        if (estimatedResultsActivity != null) {
            estimatedResultsActivity.finish();
        }
    }
}
