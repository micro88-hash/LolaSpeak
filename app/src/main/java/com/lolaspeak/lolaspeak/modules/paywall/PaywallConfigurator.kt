package com.lolaspeak.lolaspeak.modules.paywall;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor;
import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenter;
import com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/PaywallConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivity;", "getActivitySource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "getEpisodeName", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallConfigurator {
    public static final PaywallConfigurator INSTANCE = new PaywallConfigurator();

    private PaywallConfigurator() {
    }

    public final void configure(PaywallActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        PaywallRouter paywallRouter = new PaywallRouter(new WeakReference(activity));
        PaywallPresenter paywallPresenter = new PaywallPresenter(new WeakReference(activity));
        RemoteConfigService remoteConfigService = new RemoteConfigService();
        PaywallService paywallService = new PaywallService(NetworkApi.INSTANCE.getService());
        InternalAnalytics internalAnalytics = new InternalAnalytics(new WeakReference(activity));
        activity.configure(new PaywallInteractor(paywallPresenter, paywallService, internalAnalytics, new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), application2.getLocalStorage(), remoteConfigService, getActivitySource(activity), getEpisodeName(activity)), paywallRouter);
    }

    private final Source getActivitySource(PaywallActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }

    private final String getEpisodeName(PaywallActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("EPISODE_NAME_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }
}
