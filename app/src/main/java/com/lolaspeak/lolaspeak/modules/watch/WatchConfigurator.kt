package com.lolaspeak.lolaspeak.modules.watch;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment;
import com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor;
import com.lolaspeak.lolaspeak.modules.watch.networking.WatchNetworking;
import com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenter;
import com.lolaspeak.lolaspeak.modules.watch.router.WatchRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/WatchConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/watch/fragment/WatchFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchConfigurator {
    public static final WatchConfigurator INSTANCE = new WatchConfigurator();

    private WatchConfigurator() {
    }

    public final void configure(WatchFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        LocalizedActivity localizedActivity = activity instanceof LocalizedActivity ? (LocalizedActivity) activity : null;
        if (localizedActivity == null) {
            return;
        }
        WatchRouter watchRouter = new WatchRouter(new WeakReference(fragment));
        WatchPresenter watchPresenter = new WatchPresenter(new WeakReference(fragment));
        Application application = localizedActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        LeaderboardNetworking leaderboardNetworking = new LeaderboardNetworking(NetworkApi.INSTANCE.getService());
        fragment.configure(new WatchInteractor(watchPresenter, application2.getLocalStorage(), application2.getProxy(), new WatchNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), leaderboardNetworking, new LeaderboardMyXpService(new WeakReference(localizedActivity), leaderboardNetworking), application2.getMixpanelAnalytics()), watchRouter);
    }
}
