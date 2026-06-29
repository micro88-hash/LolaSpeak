package com.lolaspeak.lolaspeak.modules.review;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity;
import com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor;
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworking;
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenter;
import com.lolaspeak.lolaspeak.modules.review.router.ReviewRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.downloader.DownloaderService;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewConfiguration.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/ReviewConfiguration;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/review/activity/ReviewActivity;", "getEpisode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "getEpisodeMode", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/EpisodeMode;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReviewConfiguration {
    public static final ReviewConfiguration INSTANCE = new ReviewConfiguration();

    private ReviewConfiguration() {
    }

    public final void configure(ReviewActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ReviewRouter reviewRouter = new ReviewRouter(new WeakReference(activity));
        ReviewPresenter reviewPresenter = new ReviewPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        ReviewPresenter reviewPresenter2 = reviewPresenter;
        ReviewNetworking reviewNetworking = new ReviewNetworking(NetworkApi.INSTANCE.getService());
        MixpanelAnalyticsInput mixpanelAnalytics = application2.getMixpanelAnalytics();
        LocalStorageInput localStorage = application2.getLocalStorage();
        EpisodeInfoData episode = getEpisode(activity);
        Source source = getSource(activity);
        EpisodeMode episodeMode = getEpisodeMode(activity);
        File cacheDir = activity.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        activity.configure(new ReviewInteractor(reviewPresenter2, reviewNetworking, mixpanelAnalytics, localStorage, episode, source, episodeMode, new DownloaderService(cacheDir)), reviewRouter);
    }

    private final EpisodeInfoData getEpisode(ReviewActivity activity) {
        return (EpisodeInfoData) activity.getIntent().getParcelableExtra(ReviewActivity.EPISODE_EXTRA);
    }

    private final Source getSource(ReviewActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }

    private final EpisodeMode getEpisodeMode(ReviewActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(ReviewActivity.EPISODE_MODE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode");
        return (EpisodeMode) serializableExtra;
    }
}
