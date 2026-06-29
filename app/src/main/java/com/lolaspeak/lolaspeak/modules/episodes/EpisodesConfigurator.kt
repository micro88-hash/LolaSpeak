package com.lolaspeak.lolaspeak.modules.episodes;

import android.app.Activity;
import android.app.Application;
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity;
import com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor;
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworking;
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenter;
import com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodesConfigurator.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/EpisodesConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/episodes/activity/EpisodesActivity;", "getCourseId", "", "Landroid/app/Activity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodesConfigurator {
    public static final EpisodesConfigurator INSTANCE = new EpisodesConfigurator();

    private EpisodesConfigurator() {
    }

    public final void configure(EpisodesActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EpisodesRouter episodesRouter = new EpisodesRouter(new WeakReference(activity));
        EpisodesPresenter episodesPresenter = new EpisodesPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new EpisodesInteractor(new EpisodesNetworking(NetworkApi.INSTANCE.getService()), episodesPresenter, application2.getMixpanelAnalytics(), application2.getLocalStorage(), new PaywallService(NetworkApi.INSTANCE.getService()), getCourseId(activity)), episodesRouter);
    }

    private final int getCourseId(Activity activity) {
        return activity.getIntent().getIntExtra(EpisodesActivity.COURSE_ID_EXTRA, -1);
    }
}
