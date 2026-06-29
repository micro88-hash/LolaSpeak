package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import kotlin.Metadata;

/* compiled from: WordsToLearnInteractorInput.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/interactor/WordsToLearnInteractorInput;", "", "initialize", "", "requestToClose", "reportIssue", "skipCurrentWord", "learnCurrentWord", "playCurrentWordSound", "stopCurrentWordSound", "requestScrollToCurrentWord", "requestPracticeIfNoMoreWords", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsToLearnInteractorInput {
    void initialize();

    void learnCurrentWord();

    void playCurrentWordSound();

    void reportIssue();

    void requestPracticeIfNoMoreWords();

    void requestScrollToCurrentWord();

    void requestToClose();

    void skipCurrentWord();

    void stopCurrentWordSound();
}
