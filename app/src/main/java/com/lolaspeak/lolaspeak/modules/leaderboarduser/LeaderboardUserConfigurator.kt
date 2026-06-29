package com.lolaspeak.lolaspeak.modules.leaderboarduser;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenter;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.router.LeaderboardUserRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardUserConfigurator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/LeaderboardUserConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/activity/LeaderboardUserActivity;", "getIsEditModeExtra", "", "getAvatarUrl", "", "getUsername", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardUserConfigurator {
    public static final LeaderboardUserConfigurator INSTANCE = new LeaderboardUserConfigurator();

    private LeaderboardUserConfigurator() {
    }

    public final void configure(LeaderboardUserActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LeaderboardUserRouter leaderboardUserRouter = new LeaderboardUserRouter(new WeakReference(activity));
        LeaderboardUserPresenter leaderboardUserPresenter = new LeaderboardUserPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new LeaderboardUserInteractor(leaderboardUserPresenter, new LeaderboardNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getIsEditModeExtra(activity), getAvatarUrl(activity), getUsername(activity)), leaderboardUserRouter);
    }

    private final boolean getIsEditModeExtra(LeaderboardUserActivity activity) {
        return activity.getIntent().getBooleanExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false);
    }

    private final String getAvatarUrl(LeaderboardUserActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(LeaderboardUserActivity.AVATAR_URL_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getUsername(LeaderboardUserActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(LeaderboardUserActivity.USERNAME_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }
}
