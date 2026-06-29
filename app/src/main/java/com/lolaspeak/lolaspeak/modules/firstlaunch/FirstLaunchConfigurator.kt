package com.lolaspeak.lolaspeak.modules.firstlaunch;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity;
import com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchHelper;
import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking;
import com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/FirstLaunchConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/activity/FirstLaunchActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchConfigurator {
    public static final FirstLaunchConfigurator INSTANCE = new FirstLaunchConfigurator();

    private FirstLaunchConfigurator() {
    }

    public final void configure(FirstLaunchActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FirstLaunchRouter firstLaunchRouter = new FirstLaunchRouter(new WeakReference(activity));
        FirstLaunchPresenter firstLaunchPresenter = new FirstLaunchPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new FirstLaunchInteractor(firstLaunchPresenter, new InternalAnalytics(new WeakReference(activity)), application2.getMixpanelAnalytics(), application2.getLocalStorage(), new FirstLaunchNetworking(NetworkApi.INSTANCE.getService()), new RemoteConfigService(), new PaywallService(NetworkApi.INSTANCE.getService()), new FirstLaunchHelper(activity)), firstLaunchRouter);
    }
}
