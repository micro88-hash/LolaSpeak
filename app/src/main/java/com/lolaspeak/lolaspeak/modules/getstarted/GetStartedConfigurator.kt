package com.lolaspeak.lolaspeak.modules.getstarted;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity;
import com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractor;
import com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenter;
import com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetStartedConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/getstarted/GetStartedConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/getstarted/activity/GetStartedActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetStartedConfigurator {
    public static final GetStartedConfigurator INSTANCE = new GetStartedConfigurator();

    private GetStartedConfigurator() {
    }

    public final void configure(GetStartedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GetStartedRouter getStartedRouter = new GetStartedRouter(new WeakReference(activity));
        GetStartedPresenter getStartedPresenter = new GetStartedPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new GetStartedInteractor(getStartedPresenter, new RemoteConfigService(), new PaywallService(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity))), getStartedRouter);
    }
}
