package com.lolaspeak.lolaspeak.modules.leaderboard;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenter;
import com.lolaspeak.lolaspeak.modules.leaderboard.router.LeaderboardRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/LeaderboardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/activity/LeaderboardActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardConfigurator {
    public static final LeaderboardConfigurator INSTANCE = new LeaderboardConfigurator();

    private LeaderboardConfigurator() {
    }

    public final void configure(LeaderboardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LeaderboardRouter leaderboardRouter = new LeaderboardRouter(new WeakReference(activity));
        LeaderboardPresenter leaderboardPresenter = new LeaderboardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new LeaderboardInteractor(leaderboardPresenter, new LeaderboardNetworking(NetworkApi.INSTANCE.getService()), new RemoteConfigService(), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), leaderboardRouter);
    }
}
