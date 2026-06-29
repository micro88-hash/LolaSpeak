package com.lolaspeak.lolaspeak.modules.youtubelist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity;
import com.lolaspeak.lolaspeak.modules.youtubelist.interactor.YoutubeListInteractor;
import com.lolaspeak.lolaspeak.modules.youtubelist.networking.YoutubeListNetworking;
import com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenter;
import com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubelist/YoutubeListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/activity/YoutubeListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeListConfigurator {
    public static final YoutubeListConfigurator INSTANCE = new YoutubeListConfigurator();

    private YoutubeListConfigurator() {
    }

    public final void configure(YoutubeListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        YoutubeListRouter youtubeListRouter = new YoutubeListRouter(new WeakReference(activity));
        YoutubeListPresenter youtubeListPresenter = new YoutubeListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new YoutubeListInteractor(youtubeListPresenter, new YoutubeListNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), youtubeListRouter);
    }
}
