package com.lolaspeak.lolaspeak.modules.episodeinfo;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity;
import com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor;
import com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking;
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenter;
import com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouter;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/EpisodeInfoConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/activity/EpisodeInfoActivity;", "getEpisodeId", "", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoConfigurator {
    public static final EpisodeInfoConfigurator INSTANCE = new EpisodeInfoConfigurator();

    private EpisodeInfoConfigurator() {
    }

    public final void configure(EpisodeInfoActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EpisodeInfoRouter episodeInfoRouter = new EpisodeInfoRouter(new WeakReference(activity));
        EpisodeInfoPresenter episodeInfoPresenter = new EpisodeInfoPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new EpisodeInfoInteractor(episodeInfoPresenter, new EpisodeInfoNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), application2.getMixpanelAnalytics(), application2.getLocalStorage(), getEpisodeId(activity), getSource(activity)), episodeInfoRouter);
    }

    private final int getEpisodeId(EpisodeInfoActivity activity) {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0);
    }

    private final Source getSource(EpisodeInfoActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
