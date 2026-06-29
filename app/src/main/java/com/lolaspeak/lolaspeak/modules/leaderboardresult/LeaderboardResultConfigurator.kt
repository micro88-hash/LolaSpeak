package com.lolaspeak.lolaspeak.modules.leaderboardresult;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractor;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenter;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.router.LeaderboardResultRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResultConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/LeaderboardResultConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/activity/LeaderboardResultActivity;", "getLeaderboardResultData", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardResultConfigurator {
    public static final LeaderboardResultConfigurator INSTANCE = new LeaderboardResultConfigurator();

    private LeaderboardResultConfigurator() {
    }

    public final void configure(LeaderboardResultActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LeaderboardResultRouter leaderboardResultRouter = new LeaderboardResultRouter(new WeakReference(activity));
        LeaderboardResultPresenter leaderboardResultPresenter = new LeaderboardResultPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new LeaderboardResultInteractor(leaderboardResultPresenter, new LeaderboardNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), getLeaderboardResultData(activity)), leaderboardResultRouter);
    }

    private final LeaderboardResultData getLeaderboardResultData(LeaderboardResultActivity activity) {
        return (LeaderboardResultData) activity.getIntent().getParcelableExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA);
    }
}
