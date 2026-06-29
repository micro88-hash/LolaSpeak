package com.lolaspeak.lolaspeak.modules.cancelsubscription;

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworking;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenter;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.router.CancelSubscriptionRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelSubscriptionConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/CancelSubscriptionConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/activity/CancelSubscriptionActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CancelSubscriptionConfigurator {
    public static final CancelSubscriptionConfigurator INSTANCE = new CancelSubscriptionConfigurator();

    private CancelSubscriptionConfigurator() {
    }

    public final void configure(CancelSubscriptionActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.configure(new CancelSubscriptionInteractor(new CancelSubscriptionPresenter(new WeakReference(activity)), new CancelSubscriptionNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), new InternalAnalytics(new WeakReference(activity))), new CancelSubscriptionRouter(new WeakReference(activity)));
    }
}
