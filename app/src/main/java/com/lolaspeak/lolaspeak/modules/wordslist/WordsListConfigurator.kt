package com.lolaspeak.lolaspeak.modules.wordslist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity;
import com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor;
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking;
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenter;
import com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListConfigurator.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/WordsListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/wordslist/activity/WordsListActivity;", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "getWordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "getPackId", "", "getPackTitle", "", "getPackIcon", "getPackEmoji", "getDifficulty", "getWordsCount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListConfigurator {
    public static final WordsListConfigurator INSTANCE = new WordsListConfigurator();

    private WordsListConfigurator() {
    }

    public final void configure(WordsListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WordsListRouter wordsListRouter = new WordsListRouter(new WeakReference(activity));
        WordsListPresenter wordsListPresenter = new WordsListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new WordsListInteractor(wordsListPresenter, new WordsListNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), new LeaderboardMyXpService(new WeakReference(activity), new LeaderboardNetworking(NetworkApi.INSTANCE.getService())), application2.getLocalStorage(), application2.getMixpanelAnalytics(), getSource(activity), getWordsCollectionKind(activity), getPackId(activity), getPackTitle(activity), getPackIcon(activity), getPackEmoji(activity), getDifficulty(activity), getWordsCount(activity)), wordsListRouter);
    }

    private final Source getSource(WordsListActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }

    private final WordsCollectionKind getWordsCollectionKind(WordsListActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind");
        return (WordsCollectionKind) serializableExtra;
    }

    private final int getPackId(WordsListActivity activity) {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0);
    }

    private final String getPackTitle(WordsListActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("PACK_TITLE_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getPackIcon(WordsListActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(WordsListActivity.PACK_ICON_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getPackEmoji(WordsListActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("PACK_EMOJI_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getDifficulty(WordsListActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("DIFFICULTY_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getWordsCount(WordsListActivity activity) {
        return activity.getIntent().getIntExtra("WORDS_COUNT_EXTRA", 0);
    }
}
