package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;

/* compiled from: GrammarSpeakingInteractorInput.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/interactor/GrammarSpeakingInteractorInput;", "", "checkSecondLanguage", "", "initialize", "onCloseClicked", "close", "onDestroy", "toggleUserAudio", "startOverFromReward", "startOverClicked", "requestContinuePractice", "requestWordsCollectionSelector", "item", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "startUserAnswer", "finishUserAnswer", "sendUserAnswer", "cancelUserAnswer", "requireRewardScreen", "requestGrammar", "requestIssue", "requestTheory", "requestNextPractice", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarSpeakingInteractorInput {
    void cancelUserAnswer();

    void checkSecondLanguage();

    void close();

    void finishUserAnswer();

    void initialize();

    void onCloseClicked();

    void onDestroy();

    void requestContinuePractice();

    void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void requestGrammar();

    void requestIssue();

    void requestNextPractice();

    void requestTheory();

    void requestWordsCollectionSelector(GrammarSpeakingTaskItem item);

    void requireRewardScreen();

    void sendUserAnswer();

    void startOverClicked();

    void startOverFromReward();

    void startUserAnswer();

    void toggleUserAudio();
}
