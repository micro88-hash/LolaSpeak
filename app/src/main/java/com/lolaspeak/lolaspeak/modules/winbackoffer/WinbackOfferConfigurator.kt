package com.lolaspeak.lolaspeak.modules.winbackoffer;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor;
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworking;
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenter;
import com.lolaspeak.lolaspeak.modules.winbackoffer.router.WinbackOfferRouter;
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

/* compiled from: WinbackOfferConfigurator.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/winbackoffer/WinbackOfferConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/activity/WinbackOfferActivity;", "getActivitySource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "getEpisodeName", "", "getIsFirstOffer", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WinbackOfferConfigurator {
    public static final WinbackOfferConfigurator INSTANCE = new WinbackOfferConfigurator();

    private WinbackOfferConfigurator() {
    }

    public final void configure(WinbackOfferActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        WinbackOfferRouter winbackOfferRouter = new WinbackOfferRouter(new WeakReference(activity));
        WinbackOfferPresenter winbackOfferPresenter = new WinbackOfferPresenter(new WeakReference(activity));
        RemoteConfigService remoteConfigService = new RemoteConfigService();
        activity.configure(new WinbackOfferInteractor(winbackOfferPresenter, new WinbackOfferNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), application2.getLocalStorage(), remoteConfigService, getActivitySource(activity), getEpisodeName(activity), getIsFirstOffer(activity)), winbackOfferRouter);
    }

    private final Source getActivitySource(WinbackOfferActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }

    private final String getEpisodeName(WinbackOfferActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("EPISODE_NAME_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final boolean getIsFirstOffer(WinbackOfferActivity activity) {
        return activity.getIntent().getBooleanExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
    }
}
