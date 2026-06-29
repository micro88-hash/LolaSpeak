package com.lolaspeak.lolaspeak.modules.recent;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity;
import com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractor;
import com.lolaspeak.lolaspeak.modules.recent.networking.RecentNetworking;
import com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenter;
import com.lolaspeak.lolaspeak.modules.recent.router.RecentRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/RecentConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/recent/activity/RecentActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentConfigurator {
    public static final RecentConfigurator INSTANCE = new RecentConfigurator();

    private RecentConfigurator() {
    }

    public final void configure(RecentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RecentRouter recentRouter = new RecentRouter(new WeakReference(activity));
        RecentPresenter recentPresenter = new RecentPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new RecentInteractor(recentPresenter, new RecentNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), new PaywallService(NetworkApi.INSTANCE.getService())), recentRouter);
    }
}
