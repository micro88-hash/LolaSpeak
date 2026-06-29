package com.lolaspeak.lolaspeak.modules.cancelsubscription.router;

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelSubscriptionRouter.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/router/CancelSubscriptionRouter;", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/router/CancelSubscriptionRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/activity/CancelSubscriptionActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CancelSubscriptionRouter implements CancelSubscriptionRouterInput {
    private final WeakReference<CancelSubscriptionActivity> activity;

    public CancelSubscriptionRouter(WeakReference<CancelSubscriptionActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.router.CancelSubscriptionRouterInput
    public void close() {
        CancelSubscriptionActivity cancelSubscriptionActivity = this.activity.get();
        if (cancelSubscriptionActivity != null) {
            cancelSubscriptionActivity.finish();
        }
    }
}
