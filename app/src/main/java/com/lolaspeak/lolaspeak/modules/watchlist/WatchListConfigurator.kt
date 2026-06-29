package com.lolaspeak.lolaspeak.modules.watchlist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity;
import com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractor;
import com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworking;
import com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenter;
import com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchListConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/WatchListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/watchlist/activity/WatchListActivity;", "getWatchPackId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchListConfigurator {
    public static final WatchListConfigurator INSTANCE = new WatchListConfigurator();

    private WatchListConfigurator() {
    }

    public final void configure(WatchListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WatchListRouter watchListRouter = new WatchListRouter(new WeakReference(activity));
        WatchListPresenter watchListPresenter = new WatchListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new WatchListInteractor(watchListPresenter, new WatchListNetworking(NetworkApi.INSTANCE.getService()), application2.getMixpanelAnalytics(), application2.getLocalStorage(), new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), getWatchPackId(activity)), watchListRouter);
    }

    private final int getWatchPackId(WatchListActivity activity) {
        return activity.getIntent().getIntExtra(WatchListActivity.WATCH_PACK_ID, 0);
    }
}
