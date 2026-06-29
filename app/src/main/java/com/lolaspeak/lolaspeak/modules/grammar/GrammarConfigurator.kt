package com.lolaspeak.lolaspeak.modules.grammar;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment;
import com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor;
import com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworking;
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenter;
import com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouter;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/GrammarConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/grammar/fragment/GrammarFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarConfigurator {
    public static final GrammarConfigurator INSTANCE = new GrammarConfigurator();

    private GrammarConfigurator() {
    }

    public final void configure(GrammarFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        LocalizedActivity localizedActivity = activity instanceof LocalizedActivity ? (LocalizedActivity) activity : null;
        if (localizedActivity == null) {
            return;
        }
        GrammarRouter grammarRouter = new GrammarRouter(new WeakReference(fragment));
        GrammarPresenter grammarPresenter = new GrammarPresenter(new WeakReference(fragment));
        Application application = localizedActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        LeaderboardNetworking leaderboardNetworking = new LeaderboardNetworking(NetworkApi.INSTANCE.getService());
        fragment.configure(new GrammarInteractor(grammarPresenter, application2.getMixpanelAnalytics(), new GrammarNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), leaderboardNetworking, new LeaderboardMyXpService(new WeakReference(localizedActivity), leaderboardNetworking), application2.getLocalStorage(), new PaywallService(NetworkApi.INSTANCE.getService())), grammarRouter);
    }
}
