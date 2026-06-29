package com.lolaspeak.lolaspeak.modules.journey;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment;
import com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor;
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking;
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenter;
import com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouter;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/JourneyConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyConfigurator {
    public static final JourneyConfigurator INSTANCE = new JourneyConfigurator();

    private JourneyConfigurator() {
    }

    public final void configure(JourneyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        LocalizedActivity localizedActivity = activity instanceof LocalizedActivity ? (LocalizedActivity) activity : null;
        if (localizedActivity == null) {
            return;
        }
        JourneyRouter journeyRouter = new JourneyRouter(new WeakReference(fragment));
        JourneyPresenter journeyPresenter = new JourneyPresenter(new WeakReference(fragment));
        Application application = localizedActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        fragment.configure(new JourneyInteractor(journeyPresenter, application2.getLocalStorage(), new PaywallService(NetworkApi.INSTANCE.getService()), new JourneyNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), new LeaderboardNetworking(NetworkApi.INSTANCE.getService()), new RemoteConfigService(), new LeaderboardMyXpService(new WeakReference(localizedActivity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), application2.getMixpanelAnalytics(), new InternalAnalytics(new WeakReference(localizedActivity)), new InternalAnalyticsV2(new WeakReference(localizedActivity))), journeyRouter);
    }
}
