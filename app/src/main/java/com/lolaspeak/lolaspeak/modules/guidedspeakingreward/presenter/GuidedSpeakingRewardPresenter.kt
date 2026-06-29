package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter;

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuidedSpeakingRewardPresenter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J(\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/presenter/GuidedSpeakingRewardPresenter;", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/presenter/GuidedSpeakingRewardPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/activity/GuidedSpeakingRewardActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentTryAgain", "presentInitialData", "phrasesCount", "", "presentScore", "score", "correctMeaning", "correctGrammar", "stopProgressAudio", "presentProgressCompletedAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GuidedSpeakingRewardPresenter implements GuidedSpeakingRewardPresenterInput {
    private final WeakReference<GuidedSpeakingRewardActivityInput> activity;

    public GuidedSpeakingRewardPresenter(WeakReference<GuidedSpeakingRewardActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
    public void close() {
        GuidedSpeakingRewardActivityInput guidedSpeakingRewardActivityInput = this.activity.get();
        if (guidedSpeakingRewardActivityInput != null) {
            guidedSpeakingRewardActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
    public void presentTryAgain() {
        GuidedSpeakingRewardActivityInput guidedSpeakingRewardActivityInput = this.activity.get();
        if (guidedSpeakingRewardActivityInput != null) {
            guidedSpeakingRewardActivityInput.displayTryAgain();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
    public void presentInitialData(int phrasesCount) {
        GuidedSpeakingRewardActivityInput guidedSpeakingRewardActivityInput = this.activity.get();
        if (guidedSpeakingRewardActivityInput != null) {
            guidedSpeakingRewardActivityInput.displayInitialData(phrasesCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
    public void presentScore(int score, int phrasesCount, int correctMeaning, int correctGrammar) {
        GuidedSpeakingRewardActivityInput guidedSpeakingRewardActivityInput = this.activity.get();
        if (guidedSpeakingRewardActivityInput != null) {
            guidedSpeakingRewardActivityInput.displayScore(score, phrasesCount, correctMeaning, correctGrammar);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
    public void stopProgressAudio() {
        GuidedSpeakingRewardActivityInput guidedSpeakingRewardActivityInput = this.activity.get();
        if (guidedSpeakingRewardActivityInput != null) {
            guidedSpeakingRewardActivityInput.stopProgressAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput
    public void presentProgressCompletedAudio() {
        GuidedSpeakingRewardActivityInput guidedSpeakingRewardActivityInput = this.activity.get();
        if (guidedSpeakingRewardActivityInput != null) {
            guidedSpeakingRewardActivityInput.playProgressCompletedAudio();
        }
    }
}
