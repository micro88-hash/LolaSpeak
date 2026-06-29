package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter;

import kotlin.Metadata;

/* compiled from: GuidedSpeakingRewardPresenterInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/presenter/GuidedSpeakingRewardPresenterInput;", "", "close", "", "presentTryAgain", "presentInitialData", "phrasesCount", "", "presentScore", "score", "correctMeaning", "correctGrammar", "stopProgressAudio", "presentProgressCompletedAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GuidedSpeakingRewardPresenterInput {
    void close();

    void presentInitialData(int phrasesCount);

    void presentProgressCompletedAudio();

    void presentScore(int score, int phrasesCount, int correctMeaning, int correctGrammar);

    void presentTryAgain();

    void stopProgressAudio();
}
