package com.lolaspeak.lolaspeak.modules.wordsreward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity;
import com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor;
import com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking;
import com.lolaspeak.lolaspeak.modules.wordsreward.presenter.WordsRewardPresenter;
import com.lolaspeak.lolaspeak.modules.wordsreward.router.WordsRewardRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsRewardConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/WordsRewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/activity/WordsRewardActivity;", "getWords", "", "", "getCorrectAmount", "getExercisesAmount", "getWordsLearnedBeforePractice", "getWordsInProgressBeforePractice", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsRewardConfigurator {
    public static final WordsRewardConfigurator INSTANCE = new WordsRewardConfigurator();

    private WordsRewardConfigurator() {
    }

    public final void configure(WordsRewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WordsRewardRouter wordsRewardRouter = new WordsRewardRouter(new WeakReference(activity));
        WordsRewardPresenter wordsRewardPresenter = new WordsRewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new WordsRewardInteractor(wordsRewardPresenter, new WordsRewardNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), getWords(activity), getCorrectAmount(activity), getExercisesAmount(activity), getWordsLearnedBeforePractice(activity), getWordsInProgressBeforePractice(activity)), wordsRewardRouter);
    }

    private final List<Integer> getWords(WordsRewardActivity activity) {
        List<Integer> list;
        int[] intArrayExtra = activity.getIntent().getIntArrayExtra(WordsRewardActivity.WORDS_EXTRA);
        return (intArrayExtra == null || (list = ArraysKt.toList(intArrayExtra)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final int getCorrectAmount(WordsRewardActivity activity) {
        return activity.getIntent().getIntExtra(WordsRewardActivity.CORRECT_AMOUNT_EXTRA, 0);
    }

    private final int getExercisesAmount(WordsRewardActivity activity) {
        return activity.getIntent().getIntExtra(WordsRewardActivity.EXERCISES_AMOUNT_EXTRA, 0);
    }

    private final int getWordsLearnedBeforePractice(WordsRewardActivity activity) {
        return activity.getIntent().getIntExtra(WordsRewardActivity.WORDS_LEARNED_BEFORE_PRACTICE_EXTRA, 0);
    }

    private final int getWordsInProgressBeforePractice(WordsRewardActivity activity) {
        return activity.getIntent().getIntExtra(WordsRewardActivity.WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA, 0);
    }
}
