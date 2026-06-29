package com.lolaspeak.lolaspeak.modules.phrasepacklist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworking;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenter;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouter;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePackListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/PhrasePackListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/activity/PhrasePackListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasePackListConfigurator {
    public static final PhrasePackListConfigurator INSTANCE = new PhrasePackListConfigurator();

    private PhrasePackListConfigurator() {
    }

    public final void configure(PhrasePackListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PhrasePackListRouter phrasePackListRouter = new PhrasePackListRouter(new WeakReference(activity));
        PhrasePackListPresenter phrasePackListPresenter = new PhrasePackListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new PhrasePackListInteractor(phrasePackListPresenter, new PhrasePackListNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), phrasePackListRouter);
    }
}
