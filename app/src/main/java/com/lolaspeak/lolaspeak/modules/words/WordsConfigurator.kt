package com.lolaspeak.lolaspeak.modules.words;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment;
import com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor;
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworking;
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenter;
import com.lolaspeak.lolaspeak.modules.words.router.WordsRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/WordsConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/words/fragment/WordsFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsConfigurator {
    public static final WordsConfigurator INSTANCE = new WordsConfigurator();

    private WordsConfigurator() {
    }

    public final void configure(WordsFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        LocalizedActivity localizedActivity = activity instanceof LocalizedActivity ? (LocalizedActivity) activity : null;
        if (localizedActivity == null) {
            return;
        }
        WordsRouter wordsRouter = new WordsRouter(new WeakReference(fragment));
        WordsPresenter wordsPresenter = new WordsPresenter(new WeakReference(fragment));
        Application application = localizedActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        LeaderboardNetworking leaderboardNetworking = new LeaderboardNetworking(NetworkApi.INSTANCE.getService());
        fragment.configure(new WordsInteractor(wordsPresenter, application2.getLocalStorage(), new WordsNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), leaderboardNetworking, new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(localizedActivity), leaderboardNetworking), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(localizedActivity))), wordsRouter);
    }
}
