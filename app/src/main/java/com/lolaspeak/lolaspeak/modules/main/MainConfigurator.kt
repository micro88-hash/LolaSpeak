package com.lolaspeak.lolaspeak.modules.main;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor;
import com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking;
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenter;
import com.lolaspeak.lolaspeak.modules.main.router.MainRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainConfigurator.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/MainConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivity;", "getOpenedFromOnboardingLanguages", "", "getOpenedFromLogout", "getOpenJourneyTab", "getOpenWordsToLearn", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MainConfigurator {
    public static final MainConfigurator INSTANCE = new MainConfigurator();

    private MainConfigurator() {
    }

    public final void configure(MainActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MainRouter mainRouter = new MainRouter(new WeakReference(activity));
        MainPresenter mainPresenter = new MainPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new MainInteractor(mainPresenter, new MainNetworking(NetworkApi.INSTANCE.getService()), new LanguagesNetworking(NetworkApi.INSTANCE.getService()), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), new PaywallService(NetworkApi.INSTANCE.getService()), new RemoteConfigService(), application2.getLocalStorage(), activity.getIntent().getData(), getOpenedFromOnboardingLanguages(activity), getOpenedFromLogout(activity), getOpenJourneyTab(activity), getOpenWordsToLearn(activity)), mainRouter);
    }

    private final boolean getOpenedFromOnboardingLanguages(MainActivity activity) {
        return activity.getIntent().getBooleanExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, false);
    }

    private final boolean getOpenedFromLogout(MainActivity activity) {
        return activity.getIntent().getBooleanExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, false);
    }

    private final boolean getOpenJourneyTab(MainActivity activity) {
        return activity.getIntent().getBooleanExtra(MainActivity.OPEN_JOURNEY_TAB_EXTRA, false);
    }

    private final boolean getOpenWordsToLearn(MainActivity activity) {
        return activity.getIntent().getBooleanExtra(MainActivity.OPEN_WORDS_TO_LEARN_EXTRA, false);
    }
}
