package com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter;

import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingRewardPresenter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J \u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\fH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/presenter/FreeSpeakingRewardPresenter;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/presenter/FreeSpeakingRewardPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/activity/FreeSpeakingRewardActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentTryAgain", "presentScores", "score", "", "nativeness", "level", "", "stopProgressAudio", "presentProgressCompletedAudio", "presentTasks", "totalTasks", "completedTasks", "presentWordsSpoken", "wordsSpoken", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingRewardPresenter implements FreeSpeakingRewardPresenterInput {
    private final WeakReference<FreeSpeakingRewardActivityInput> activity;

    public FreeSpeakingRewardPresenter(WeakReference<FreeSpeakingRewardActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void close() {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentTryAgain() {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.displayTryAgain();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentScores(int score, int nativeness, String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.displayScores(score, nativeness, level);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void stopProgressAudio() {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.stopProgressAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentProgressCompletedAudio() {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.playProgressCompletedAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentTasks(int totalTasks, int completedTasks) {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.displayTasks(totalTasks, completedTasks);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentWordsSpoken(int wordsSpoken) {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.displayWordsSpoken(wordsSpoken);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentPaywall() {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput
    public void presentWinbackOffer() {
        FreeSpeakingRewardActivityInput freeSpeakingRewardActivityInput = this.activity.get();
        if (freeSpeakingRewardActivityInput != null) {
            freeSpeakingRewardActivityInput.displayWinbackOffer();
        }
    }
}
