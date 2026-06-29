package com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter;

import kotlin.Metadata;

/* compiled from: FreeSpeakingRewardPresenterInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J \u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/presenter/FreeSpeakingRewardPresenterInput;", "", "close", "", "presentTryAgain", "presentScores", "score", "", "nativeness", "level", "", "stopProgressAudio", "presentProgressCompletedAudio", "presentTasks", "totalTasks", "completedTasks", "presentWordsSpoken", "wordsSpoken", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingRewardPresenterInput {
    void close();

    void presentPaywall();

    void presentProgressCompletedAudio();

    void presentScores(int score, int nativeness, String level);

    void presentTasks(int totalTasks, int completedTasks);

    void presentTryAgain();

    void presentWinbackOffer();

    void presentWordsSpoken(int wordsSpoken);

    void stopProgressAudio();
}
