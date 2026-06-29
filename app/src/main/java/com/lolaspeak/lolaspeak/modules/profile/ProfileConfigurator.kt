package com.lolaspeak.lolaspeak.modules.profile;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenter;
import com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProfileConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/ProfileConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/profile/activity/ProfileActivity;", "getScrollToStreak", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProfileConfigurator {
    public static final ProfileConfigurator INSTANCE = new ProfileConfigurator();

    private ProfileConfigurator() {
    }

    public final void configure(ProfileActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ProfileRouter profileRouter = new ProfileRouter(new WeakReference(activity));
        ProfilePresenter profilePresenter = new ProfilePresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new ProfileInteractor(profilePresenter, application2.getLocalStorage(), new RemoteConfigService(), new PaywallService(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), new LeaderboardNetworking(NetworkApi.INSTANCE.getService()), getScrollToStreak(activity), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity))), profileRouter);
    }

    private final boolean getScrollToStreak(ProfileActivity activity) {
        return activity.getIntent().getBooleanExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, false);
    }
}
