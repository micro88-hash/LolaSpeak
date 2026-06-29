package com.lolaspeak.lolaspeak.modules.wordscollectionlist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworking;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenter;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionListConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/WordsCollectionListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/activity/WordsCollectionListActivity;", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionListConfigurator {
    public static final WordsCollectionListConfigurator INSTANCE = new WordsCollectionListConfigurator();

    private WordsCollectionListConfigurator() {
    }

    public final void configure(WordsCollectionListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WordsCollectionListRouter wordsCollectionListRouter = new WordsCollectionListRouter(new WeakReference(activity));
        WordsCollectionListPresenter wordsCollectionListPresenter = new WordsCollectionListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new WordsCollectionListInteractor(wordsCollectionListPresenter, new WordsCollectionListNetworking(NetworkApi.INSTANCE.getService()), application2.getMixpanelAnalytics(), application2.getLocalStorage(), getSource(activity)), wordsCollectionListRouter);
    }

    private final Source getSource(WordsCollectionListActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
