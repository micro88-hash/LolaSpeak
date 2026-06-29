package com.lolaspeak.lolaspeak.modules.wordstolearn;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworking;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity;
import com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking;
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenter;
import com.lolaspeak.lolaspeak.modules.wordstolearn.router.WordsToLearnRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsToLearnConfigurator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/WordsToLearnConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/activity/WordsToLearnActivity;", "getJourneyItemId", "", "getIaContentId", "getUseWordFromWidget", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsToLearnConfigurator {
    public static final WordsToLearnConfigurator INSTANCE = new WordsToLearnConfigurator();

    private WordsToLearnConfigurator() {
    }

    public final void configure(WordsToLearnActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WordsToLearnRouter wordsToLearnRouter = new WordsToLearnRouter(new WeakReference(activity));
        WordsToLearnPresenter wordsToLearnPresenter = new WordsToLearnPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new WordsToLearnInteractor(wordsToLearnPresenter, new WordsToLearnNetworking(NetworkApi.INSTANCE.getService()), new WordsNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getJourneyItemId(activity), getIaContentId(activity), getUseWordFromWidget(activity)), wordsToLearnRouter);
    }

    private final int getJourneyItemId(WordsToLearnActivity activity) {
        return activity.getIntent().getIntExtra("JOURNEY_ITEM_ID_EXTRA", 0);
    }

    private final int getIaContentId(WordsToLearnActivity activity) {
        return activity.getIntent().getIntExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, 0);
    }

    private final boolean getUseWordFromWidget(WordsToLearnActivity activity) {
        return activity.getIntent().getBooleanExtra(WordsToLearnActivity.USE_WORD_FROM_WIDGET_EXTRA, false);
    }
}
