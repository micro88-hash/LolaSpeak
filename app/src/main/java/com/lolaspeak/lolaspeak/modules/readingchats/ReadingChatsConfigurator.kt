package com.lolaspeak.lolaspeak.modules.readingchats;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity;
import com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor;
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworking;
import com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenter;
import com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatsConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/ReadingChatsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/readingchats/activity/ReadingChatsActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatsConfigurator {
    public static final ReadingChatsConfigurator INSTANCE = new ReadingChatsConfigurator();

    private ReadingChatsConfigurator() {
    }

    public final void configure(ReadingChatsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ReadingChatsRouter readingChatsRouter = new ReadingChatsRouter(new WeakReference(activity));
        ReadingChatsPresenter readingChatsPresenter = new ReadingChatsPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new ReadingChatsInteractor(readingChatsPresenter, new ReadingChatsNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), application2.getLocalStorage(), application2.getMixpanelAnalytics(), application2.getProxy()), readingChatsRouter);
    }
}
