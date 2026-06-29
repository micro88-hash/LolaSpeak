package com.lolaspeak.lolaspeak.modules.languagetest;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity;
import com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor;
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking;
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenter;
import com.lolaspeak.lolaspeak.modules.languagetest.router.LanguageTestRouter;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguageTestConfigurator.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/LanguageTestConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/languagetest/activity/LanguageTestActivity;", "getStartPracticeAfter", "", "getShowExtendedTest", "getShowPrepareScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestConfigurator {
    public static final LanguageTestConfigurator INSTANCE = new LanguageTestConfigurator();

    private LanguageTestConfigurator() {
    }

    public final void configure(LanguageTestActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LanguageTestRouter languageTestRouter = new LanguageTestRouter(new WeakReference(activity));
        LanguageTestPresenter languageTestPresenter = new LanguageTestPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new LanguageTestInteractor(languageTestPresenter, new LanguageTestNetworking(NetworkApi.INSTANCE.getService()), new WordsToLearnNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), getStartPracticeAfter(activity), getShowExtendedTest(activity), getShowPrepareScreen(activity)), languageTestRouter);
    }

    private final boolean getStartPracticeAfter(LanguageTestActivity activity) {
        return activity.getIntent().getBooleanExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false);
    }

    private final boolean getShowExtendedTest(LanguageTestActivity activity) {
        return activity.getIntent().getBooleanExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, false);
    }

    private final boolean getShowPrepareScreen(LanguageTestActivity activity) {
        return activity.getIntent().getBooleanExtra(LanguageTestActivity.SHOW_PREPARE_SCREEN_EXTRA, false);
    }
}
