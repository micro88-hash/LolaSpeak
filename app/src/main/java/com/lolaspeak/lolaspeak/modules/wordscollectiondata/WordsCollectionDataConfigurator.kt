package com.lolaspeak.lolaspeak.modules.wordscollectiondata;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenter;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionDataConfigurator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/WordsCollectionDataConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/activity/WordsCollectionDataActivity;", "getPackId", "", "getPackTitle", "", "getPackEmoji", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionDataConfigurator {
    public static final WordsCollectionDataConfigurator INSTANCE = new WordsCollectionDataConfigurator();

    private WordsCollectionDataConfigurator() {
    }

    public final void configure(WordsCollectionDataActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WordsCollectionDataRouter wordsCollectionDataRouter = new WordsCollectionDataRouter(new WeakReference(activity));
        WordsCollectionDataPresenter wordsCollectionDataPresenter = new WordsCollectionDataPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new WordsCollectionDataInteractor(wordsCollectionDataPresenter, new WordsCollectionDataNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getPackId(activity), getPackTitle(activity), getPackEmoji(activity)), wordsCollectionDataRouter);
    }

    private final int getPackId(WordsCollectionDataActivity activity) {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0);
    }

    private final String getPackTitle(WordsCollectionDataActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("PACK_TITLE_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getPackEmoji(WordsCollectionDataActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("PACK_EMOJI_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }
}
