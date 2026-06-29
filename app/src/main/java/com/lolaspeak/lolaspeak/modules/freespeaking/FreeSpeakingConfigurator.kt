package com.lolaspeak.lolaspeak.modules.freespeaking;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor;
import com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking;
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenter;
import com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouter;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/FreeSpeakingConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/activity/FreeSpeakingActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingConfigurator {
    public static final FreeSpeakingConfigurator INSTANCE = new FreeSpeakingConfigurator();

    private FreeSpeakingConfigurator() {
    }

    public final void configure(FreeSpeakingActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FreeSpeakingRouter freeSpeakingRouter = new FreeSpeakingRouter(new WeakReference(activity));
        FreeSpeakingPresenter freeSpeakingPresenter = new FreeSpeakingPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new FreeSpeakingInteractor(freeSpeakingPresenter, new FreeSpeakingNetworking(NetworkApi.INSTANCE.getService()), new FreeSpeakingCategoryNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), application2.getMixpanelAnalytics(), application2.getLocalStorage()), freeSpeakingRouter);
    }
}
