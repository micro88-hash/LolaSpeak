package com.lolaspeak.lolaspeak.modules.favoritesadd;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking;
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenter;
import com.lolaspeak.lolaspeak.modules.favoritesadd.router.FavoritesAddRouter;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesAddConfigurator.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/FavoritesAddConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/activity/FavoritesAddActivity;", "getPhraseText", "", "getPhraseTranslation", "getPhraseId", "", "(Lcom/lolaspeak/lolaspeak/modules/favoritesadd/activity/FavoritesAddActivity;)Ljava/lang/Integer;", "getEnglishLevel", "getWordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "getTopicId", "getSpeakerName", "getPackId", "getEpisodeId", "getCourseName", "getTipId", "getWordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "getWordsUserPackIdExtra", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FavoritesAddConfigurator {
    public static final FavoritesAddConfigurator INSTANCE = new FavoritesAddConfigurator();

    private FavoritesAddConfigurator() {
    }

    public final void configure(FavoritesAddActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FavoritesAddRouter favoritesAddRouter = new FavoritesAddRouter(new WeakReference(activity));
        FavoritesAddPresenter favoritesAddPresenter = new FavoritesAddPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new FavoritesAddInteractor(favoritesAddPresenter, new FavoritesAddNetworking(NetworkApi.INSTANCE.getService()), new WordsListNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getPhraseText(activity), getPhraseTranslation(activity), getPhraseId(activity), getEnglishLevel(activity), getWordsAddedSource(activity), getTopicId(activity), getSpeakerName(activity), getPackId(activity), getEpisodeId(activity), getCourseName(activity), getTipId(activity), getWordsCollectionKind(activity), getWordsUserPackIdExtra(activity)), favoritesAddRouter);
    }

    private final String getPhraseText(FavoritesAddActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("PHRASE_TEXT_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getPhraseTranslation(FavoritesAddActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final Integer getPhraseId(FavoritesAddActivity activity) {
        int intExtra = activity.getIntent().getIntExtra("PHRASE_ID_EXTRA", 0);
        if (intExtra <= 0) {
            return null;
        }
        return Integer.valueOf(intExtra);
    }

    private final String getEnglishLevel(FavoritesAddActivity activity) {
        return activity.getIntent().getStringExtra(FavoritesAddActivity.ENGLISH_LEVEL_EXTRA);
    }

    private final FavoritesWordsAddedSource getWordsAddedSource(FavoritesAddActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource");
        return (FavoritesWordsAddedSource) serializableExtra;
    }

    private final int getTopicId(FavoritesAddActivity activity) {
        return activity.getIntent().getIntExtra(FavoritesAddActivity.TOPIC_ID_EXTRA, -1);
    }

    private final String getSpeakerName(FavoritesAddActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(FavoritesAddActivity.SPEAKER_NAME_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getPackId(FavoritesAddActivity activity) {
        return activity.getIntent().getIntExtra(FavoritesAddActivity.PRONUNCIATION_PACK_ID_EXTRA, -1);
    }

    private final int getEpisodeId(FavoritesAddActivity activity) {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", -1);
    }

    private final String getCourseName(FavoritesAddActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(FavoritesAddActivity.COURSE_NAME_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getTipId(FavoritesAddActivity activity) {
        return activity.getIntent().getIntExtra("TIP_ID_EXTRA", -1);
    }

    private final WordsCollectionKind getWordsCollectionKind(FavoritesAddActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind");
        return (WordsCollectionKind) serializableExtra;
    }

    private final int getWordsUserPackIdExtra(FavoritesAddActivity activity) {
        return activity.getIntent().getIntExtra("WORDS_USER_PACK_ID_EXTRA", -1);
    }
}
