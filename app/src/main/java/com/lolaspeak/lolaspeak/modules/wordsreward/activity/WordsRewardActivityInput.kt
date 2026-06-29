package com.lolaspeak.lolaspeak.modules.wordsreward.activity;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsRewardActivityInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\fH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/activity/WordsRewardActivityInput;", "", "close", "", "displayScore", "score", "", "stopProgressAudio", "playProgressCompletedAudio", "displayCompletedWords", "newLearned", "completed", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "displayInProgressWords", "newInProgress", "inProgress", "displayShowTranslations", "value", "", "displayActivityResult", "completedIds", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsRewardActivityInput {
    void close();

    void displayActivityResult(List<Integer> completedIds);

    void displayCompletedWords(int newLearned, List<WordsProgressPackItem> completed);

    void displayInProgressWords(int newInProgress, List<WordsProgressPackItem> inProgress);

    void displayScore(int score);

    void displayShowTranslations(boolean value);

    void playProgressCompletedAudio();

    void stopProgressAudio();
}
