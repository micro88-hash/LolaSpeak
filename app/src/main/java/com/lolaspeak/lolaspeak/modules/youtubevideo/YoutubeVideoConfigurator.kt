package com.lolaspeak.lolaspeak.modules.youtubevideo;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity;
import com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractor;
import com.lolaspeak.lolaspeak.modules.youtubevideo.presenter.YoutubeVideoPresenter;
import com.lolaspeak.lolaspeak.modules.youtubevideo.router.YoutubeVideoRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeVideoConfigurator.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubevideo/YoutubeVideoConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/youtubevideo/activity/YoutubeVideoActivity;", "getVideoId", "", "getVideoCover", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeVideoConfigurator {
    public static final YoutubeVideoConfigurator INSTANCE = new YoutubeVideoConfigurator();

    private YoutubeVideoConfigurator() {
    }

    public final void configure(YoutubeVideoActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        YoutubeVideoRouter youtubeVideoRouter = new YoutubeVideoRouter(new WeakReference(activity));
        YoutubeVideoPresenter youtubeVideoPresenter = new YoutubeVideoPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new YoutubeVideoInteractor(youtubeVideoPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getVideoId(activity), getVideoCover(activity)), youtubeVideoRouter);
    }

    private final String getVideoId(YoutubeVideoActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getVideoCover(YoutubeVideoActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }
}
