package com.lolaspeak.lolaspeak.modules.wordsreward.presenter;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsRewardPresenterInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\fH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/presenter/WordsRewardPresenterInput;", "", "close", "", "presentScore", "score", "", "stopProgressAudio", "presentProgressCompletedAudio", "presentCompletedWords", "newLearned", "completed", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "presentInProgressWords", "newInProgress", "inProgress", "presentShowTranslations", "value", "", "presentActivityResult", "completedIds", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsRewardPresenterInput {
    void close();

    void presentActivityResult(List<Integer> completedIds);

    void presentCompletedWords(int newLearned, List<WordsProgressPackItem> completed);

    void presentInProgressWords(int newInProgress, List<WordsProgressPackItem> inProgress);

    void presentProgressCompletedAudio();

    void presentScore(int score);

    void presentShowTranslations(boolean value);

    void stopProgressAudio();
}
