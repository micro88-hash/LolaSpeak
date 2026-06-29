package com.lolaspeak.lolaspeak.modules.freespeakingcategory;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor.FreeSpeakingCategoryInteractor;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenter;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouter;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryConfigurator.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/FreeSpeakingCategoryConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/activity/FreeSpeakingCategoryActivity;", "getCategoryId", "", "getCategoryName", "", "getCategoryImage", "getIsMyTopicsExtra", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryConfigurator {
    public static final FreeSpeakingCategoryConfigurator INSTANCE = new FreeSpeakingCategoryConfigurator();

    private FreeSpeakingCategoryConfigurator() {
    }

    public final void configure(FreeSpeakingCategoryActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FreeSpeakingCategoryRouter freeSpeakingCategoryRouter = new FreeSpeakingCategoryRouter(new WeakReference(activity));
        FreeSpeakingCategoryPresenter freeSpeakingCategoryPresenter = new FreeSpeakingCategoryPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new FreeSpeakingCategoryInteractor(freeSpeakingCategoryPresenter, new FreeSpeakingCategoryNetworking(NetworkApi.INSTANCE.getService()), application2.getMixpanelAnalytics(), application2.getLocalStorage(), new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), getCategoryId(activity), getCategoryName(activity), getCategoryImage(activity), getIsMyTopicsExtra(activity)), freeSpeakingCategoryRouter);
    }

    private final int getCategoryId(FreeSpeakingCategoryActivity activity) {
        return activity.getIntent().getIntExtra(FreeSpeakingCategoryActivity.CATEGORY_ID_EXTRA, 0);
    }

    private final String getCategoryName(FreeSpeakingCategoryActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(FreeSpeakingCategoryActivity.CATEGORY_NAME_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getCategoryImage(FreeSpeakingCategoryActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(FreeSpeakingCategoryActivity.CATEGORY_IMAGE_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final boolean getIsMyTopicsExtra(FreeSpeakingCategoryActivity activity) {
        return activity.getIntent().getBooleanExtra(FreeSpeakingCategoryActivity.IS_MY_TOPICS_EXTRA, false);
    }
}
