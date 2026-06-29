package com.lolaspeak.lolaspeak.modules.freespeakingreward.activity;

import kotlin.Metadata;

/* compiled from: FreeSpeakingRewardActivityInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J \u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/activity/FreeSpeakingRewardActivityInput;", "", "close", "", "displayTryAgain", "displayScores", "score", "", "nativeness", "level", "", "stopProgressAudio", "playProgressCompletedAudio", "displayTasks", "totalTasks", "completedTasks", "displayWordsSpoken", "wordsCount", "displayPaywall", "displayWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingRewardActivityInput {
    void close();

    void displayPaywall();

    void displayScores(int score, int nativeness, String level);

    void displayTasks(int totalTasks, int completedTasks);

    void displayTryAgain();

    void displayWinbackOffer();

    void displayWordsSpoken(int wordsCount);

    void playProgressCompletedAudio();

    void stopProgressAudio();
}
