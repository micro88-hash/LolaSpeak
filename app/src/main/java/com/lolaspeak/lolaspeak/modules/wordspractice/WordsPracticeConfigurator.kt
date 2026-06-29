package com.lolaspeak.lolaspeak.modules.wordspractice;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor;
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking;
import com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenter;
import com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.grammar.GrammarService;
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeConfigurator.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/WordsPracticeConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/activity/WordsPracticeActivity;", "getWordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "getPackId", "", "getWords", "", "getDifficulty", "", "getWordsCount", "getJourneyItemId", "getJourneyWordsType", "getGrammarTopicId", "getGrammarProgramId", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeConfigurator {
    public static final WordsPracticeConfigurator INSTANCE = new WordsPracticeConfigurator();

    private WordsPracticeConfigurator() {
    }

    public final void configure(WordsPracticeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WordsPracticeRouter wordsPracticeRouter = new WordsPracticeRouter(new WeakReference(activity));
        WordsPracticePresenter wordsPracticePresenter = new WordsPracticePresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new WordsPracticeInteractor(wordsPracticePresenter, application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), new WordsPracticeNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), new Recognizer(activity, true), new GrammarService(), new RemoteConfigService(), getWordsCollectionKind(activity), getPackId(activity), getWords(activity), getDifficulty(activity), getWordsCount(activity), getJourneyItemId(activity), getJourneyWordsType(activity), getGrammarTopicId(activity), getGrammarProgramId(activity), getSource(activity)), wordsPracticeRouter);
    }

    private final WordsCollectionKind getWordsCollectionKind(WordsPracticeActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind");
        return (WordsCollectionKind) serializableExtra;
    }

    private final int getPackId(WordsPracticeActivity activity) {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0);
    }

    private final List<Integer> getWords(WordsPracticeActivity activity) {
        List<Integer> list;
        int[] intArrayExtra = activity.getIntent().getIntArrayExtra("WORDS_TO_LEARN_EXTRA");
        return (intArrayExtra == null || (list = ArraysKt.toList(intArrayExtra)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final String getDifficulty(WordsPracticeActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("DIFFICULTY_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getWordsCount(WordsPracticeActivity activity) {
        return activity.getIntent().getIntExtra("WORDS_COUNT_EXTRA", 0);
    }

    private final int getJourneyItemId(WordsPracticeActivity activity) {
        return activity.getIntent().getIntExtra("JOURNEY_ITEM_ID_EXTRA", 0);
    }

    private final String getJourneyWordsType(WordsPracticeActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(WordsPracticeActivity.JOURNEY_WORDS_TYPE_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getGrammarTopicId(WordsPracticeActivity activity) {
        return activity.getIntent().getIntExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, 0);
    }

    private final int getGrammarProgramId(WordsPracticeActivity activity) {
        return activity.getIntent().getIntExtra("GRAMMAR_PROGRAM_ID_EXTRA", 0);
    }

    private final Source getSource(WordsPracticeActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
